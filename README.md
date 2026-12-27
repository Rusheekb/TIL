# TIL — Today I Learned

My hands-on learning log for data engineering and ML tooling. Each top-level folder is one topic; each subfolder inside it is a self-contained exercise or tutorial with its own instructions and dependencies.

## Topics

| Topic | Exercise | What it covers |
|---|---|---|
| **Airflow** | [airflow/stock-pipeline](airflow/stock-pipeline) | Running Airflow with Docker Compose; a stock-data DAG with extract → transform steps |
| **Docker + Kubernetes** | [docker/extractor](docker/extractor) | Containerising a Python script (slim pinned base image, layer caching, non-root user, env-var config, exit codes), then running it as a Pod (`pod.yaml`): resource requests/limits, restart policy, Secrets via `secretKeyRef`, `securityContext`; debugging ImagePullBackOff, CrashLoopBackOff, OOMKilled and Pending |
| **Kubernetes** | [kubernetes/nana-mongo-webapp](kubernetes/nana-mongo-webapp) | MongoDB + web app with Deployments, Services, a ConfigMap and a Secret (TechWorld with Nana's crash course) |
| **Java** | [java/bro-code-course](java/bro-code-course) | Java language fundamentals following Bro Code's course, one package per lesson (plain Java, no build tool) |
| **Spring Boot** | [spring-boot/amigoscode-intro](spring-boot/amigoscode-intro) | Spring Boot basics following Amigoscode's beginner tutorial (Maven, Spring Web) |
| **Python** | [python/bro-code-course](python/bro-code-course) | Bro Code's Python course projects: basics, small games, `pygame` sound, and PyQt5 apps including a weather app that calls a REST API with the key from an environment variable |
| **Python** | [python/expense-tracker](python/expense-tracker) | Expense tracker as a command-line script, then a Flask web app with JSON storage and a category chart |
| **Python** | [python/password-manager](python/password-manager) | Command-line password manager: Fernet encryption, JSON storage, pytest fixtures |

<!-- Add a row here each time you start a new exercise. -->

## Conventions

- **One folder per topic, one subfolder per exercise.** Each exercise has its own `README.md` and, if it needs packages, its own `requirements.txt` and `.venv/`.
- **No data or models in git.** Datasets, model weights and logs are ignored; each exercise's README says where to get its data.
- **No secrets in git.** Use a local `.env` (ignored) or Kubernetes Secrets created from the command line.
- **Commit messages start with the topic**, e.g. `docker: add securityContext to pod`.

## Setting up a Python exercise

```bash
cd <topic>/<exercise>
python3 -m venv .venv
source .venv/bin/activate
pip install -r requirements.txt
```
