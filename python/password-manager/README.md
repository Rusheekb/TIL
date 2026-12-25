# Password manager (command line)

A menu-driven script that generates, encrypts, stores, retrieves and deletes passwords. A learning exercise, so don't use it for real passwords.

## What it covers

- Symmetric encryption with `cryptography` (Fernet)
- Saving encrypted values to a JSON file
- Testing with `pytest`, using a fixture and `monkeypatch` to keep tests away from the real file

## Run

```bash
python3 -m venv .venv
source .venv/bin/activate
pip install -r requirements.txt
python project.py   # the app
pytest              # the tests
```

The first run creates `secret.key` (the encryption key) and `passwords.json`. Both are ignored by git and should never be committed.
