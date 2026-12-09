from pathlib import Path

from validator import validate_file

SPECS = Path(__file__).parent / "specs"


def check(filename):
    return validate_file(SPECS / filename)


def test_good_spec_has_no_errors():
    assert check("good.yaml") == []


def test_missing_fields_reports_schedule_and_image():
    errors = check("missing_fields.yaml")
    assert "Missing required field: schedule" in errors
    assert "Task 'extract' is missing required field: image" in errors


def test_duplicate_ids_are_reported():
    errors = check("duplicate_ids.yaml")
    assert "Duplicate task ID found: extract" in errors


def test_bad_names_are_reported():
    errors = check("bad_names.yaml")
    assert (
        "workflow_name '../evil' must contain only letters, digits and underscores, "
        "and must not start with a digit" in errors
    )
    assert (
        "Task '1st-task' id must contain only letters, digits and underscores, "
        "and must not start with a digit" in errors
    )
    # The bad id is kept out of the known ids, so depending on it is an unknown dependency.
    assert "Task 'load' has unknown dependency: 1st-task" in errors
    assert len(errors) == 3


def test_unknown_dependency_is_reported():
    errors = check("unknown_dep.yaml")
    assert "Task 'load' has unknown dependency: transfrom" in errors


def test_depends_on_string_gives_one_clear_error():
    errors = check("depends_on_string.yaml")
    # One message about the type, not one "unknown dependency" per character.
    assert errors == ["Task 'load' field 'depends_on' must be a list (write [extract])"]


def test_wrong_types_are_reported_without_crashing():
    errors = check("wrong_types.yaml")
    assert "Task 'extract' field 'image' must be a string, got int: 123" in errors
    assert "Task #2 field 'id' must be a string, got list: ['a', 'b']" in errors


def test_yaml_syntax_error_becomes_a_message():
    errors = check("bad_syntax.yaml")
    assert len(errors) == 1
    assert errors[0].startswith("Invalid YAML in")


def test_missing_file_becomes_a_message():
    errors = check("does_not_exist.yaml")
    assert len(errors) == 1
    assert errors[0].startswith("Spec file not found:")


def test_task_depending_on_itself_is_a_cycle():
    errors = check("self_cycle.yaml")
    assert errors == ["Dependency cycle: these tasks can never run: extract"]


def test_two_tasks_depending_on_each_other_is_a_cycle():
    errors = check("two_task_cycle.yaml")
    assert errors == ["Dependency cycle: these tasks can never run: a, b"]


def test_diamond_is_not_a_cycle():
    # d waits on two tasks, so it only becomes ready once both b and c are done.
    assert check("diamond.yaml") == []
