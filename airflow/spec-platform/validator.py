import re
from collections import deque

import yaml

# Names become Python variables and file names, so only this shape is allowed.
SAFE_NAME = re.compile(r"[a-zA-Z_][a-zA-Z0-9_]*")
NAME_RULE = "must contain only letters, digits and underscores, and must not start with a digit"

def load_spec(path):
    with open(path, "r") as f:
        return yaml.safe_load(f)

def validate_file(path) -> list[str]:
    """Load and validate a spec file, turning file and YAML problems into error messages."""
    try:
        spec = load_spec(path)
    except FileNotFoundError:
        return [f"Spec file not found: {path}"]
    except yaml.YAMLError as e:
        return [f"Invalid YAML in {path}: {describe_yaml_error(e)}"]
    return validate(spec)

def describe_yaml_error(e) -> str:
    # PyYAML errors carry the problem and where it was found; str(e) is a multi-line dump.
    problem = getattr(e, "problem", None) or "could not parse file"
    mark = getattr(e, "problem_mark", None)
    message = f"{problem} (line {mark.line + 1})" if mark else problem
    context = getattr(e, "context", None)
    context_mark = getattr(e, "context_mark", None)
    if context and context_mark:
        message += f", {context} started at line {context_mark.line + 1}"
    return message

def is_name(value) -> bool:
    """True for a non-empty string: the only kind of value usable as a task id or reference."""
    return isinstance(value, str) and value != ""

def is_safe_name(value) -> bool:
    """True for a string matching SAFE_NAME in full: usable as a workflow name or task id."""
    # fullmatch, not match: match only checks the start, and its $ allows a trailing newline.
    return isinstance(value, str) and SAFE_NAME.fullmatch(value) is not None

def task_label(i, task) -> str:
    task_id = task.get("id")
    return f"Task '{task_id}'" if is_name(task_id) else f"Task #{i}"

def find_cycle(tasks) -> list[str]:
    """Return the ids of tasks that can never run because of a dependency cycle, in spec order.

    Uses Kahn's algorithm. Tasks and dependencies that validate() already reports as malformed
    are left out, so this only looks at the graph it can trust.
    """
    # Build the graph: for each task id, which ids it waits on.
    waits_on = {}
    for task in tasks:
        if isinstance(task, dict) and is_safe_name(task.get("id")):
            depends_on = task.get("depends_on")
            # A duplicate id merges into the first: the duplicate is reported elsewhere.
            waits_on.setdefault(task["id"], [])
            if isinstance(depends_on, list):
                waits_on[task["id"]].extend(dep for dep in depends_on if is_name(dep))
    # Drop unknown dependencies (reported elsewhere); otherwise their tasks would look stuck.
    for task_id, deps in waits_on.items():
        waits_on[task_id] = [dep for dep in deps if dep in waits_on]

    # 1. For each task, count how many dependencies it's waiting on,
    #    and record the reverse edge so a finished task can find who was waiting on it.
    remaining = {task_id: len(deps) for task_id, deps in waits_on.items()}
    dependents = {task_id: [] for task_id in waits_on}
    for task_id, deps in waits_on.items():
        for dep in deps:
            dependents[dep].append(task_id)

    # 2. Every task with nothing left to wait on is ready.
    ready = deque(task_id for task_id, count in remaining.items() if count == 0)

    # 3. Take a ready task, mark it done, and release everything waiting on it.
    done = set()
    while ready:
        task_id = ready.popleft()
        done.add(task_id)
        for dependent in dependents[task_id]:
            remaining[dependent] -= 1
            if remaining[dependent] == 0:
                ready.append(dependent)

    # 4. Whatever never became ready is in a cycle, or waits on a task that is.
    return [task_id for task_id in waits_on if task_id not in done]

def validate(spec) -> list[str]:
    errors = []

    # An empty YAML file loads as None; anything that isn't a mapping can't be checked.
    if not isinstance(spec, dict):
        return ["Spec must be a YAML mapping (file is empty or not key: value pairs)"]

    fields = ["workflow_name", "schedule", "tasks"]

    for field in fields:
        if spec.get(field) is None:
            errors.append(f"Missing required field: {field}")

    # A missing workflow_name was reported above; only check one that is present.
    workflow_name = spec.get("workflow_name")
    if workflow_name is not None and not is_safe_name(workflow_name):
        errors.append(f"workflow_name '{workflow_name}' {NAME_RULE}")

    # Record the problem and stop: every check below needs a non-empty list of tasks.
    tasks = spec.get("tasks")
    if tasks is None:
        return errors
    if not isinstance(tasks, list):
        errors.append("Field 'tasks' must be a list")
        return errors
    if not tasks:
        errors.append("Field 'tasks' must not be empty")
        return errors

    task_fields = ["id", "image", "command"]
    seen = set()
    for i, task in enumerate(tasks, start=1):
        if not isinstance(task, dict):
            errors.append(f"Task #{i} must be a mapping of fields")
            continue

        label = task_label(i, task)

        for field in task_fields:
            value = task.get(field)
            if value is None or value == "":
                errors.append(f"{label} is missing required field: {field}")
            elif not isinstance(value, str):
                errors.append(
                    f"{label} field '{field}' must be a string, got {type(value).__name__}: {value}"
                )

        # The type checks above already reported a non-string image.
        image = task.get("image")
        if isinstance(image, str) and image.endswith(":latest"):
            errors.append(f"{label} uses a ':latest' image tag: {image}")

        # A missing or non-string id was reported above; a list can't go in a set anyway.
        task_id = task.get("id")
        if not is_name(task_id):
            continue
        # Kept out of seen, so a depends_on naming it is reported as unknown.
        if not is_safe_name(task_id):
            errors.append(f"{label} id {NAME_RULE}")
            continue
        if task_id in seen:
            errors.append(f"Duplicate task ID found: {task_id}")
        seen.add(task_id)

    # Separate loop: a task may depend on one defined later, so all ids must be known first.
    for i, task in enumerate(tasks, start=1):
        if not isinstance(task, dict):
            continue
        label = task_label(i, task)
        depends_on = task.get("depends_on")
        if depends_on is None:
            continue

        # Looping over a string would check it one character at a time.
        if not isinstance(depends_on, list):
            hint = f" (write [{depends_on}])" if isinstance(depends_on, str) else ""
            errors.append(f"{label} field 'depends_on' must be a list{hint}")
            continue

        for dep in depends_on:
            if not is_name(dep):
                errors.append(f"{label} has a depends_on entry that is not a task name: {dep}")
            elif dep not in seen:
                errors.append(f"{label} has unknown dependency: {dep}")

    stuck = find_cycle(tasks)
    if stuck:
        errors.append(f"Dependency cycle: these tasks can never run: {', '.join(stuck)}")

    return errors
