# Expense tracker (Flask)

An expense tracker built twice: first as a command-line script, then as a small Flask web app. Both save to a local `expenses.json`, which is created on first use and ignored by git.

## What it covers

- Flask routes, form handling and Jinja templates
- Reading and writing JSON as simple storage
- Totals by category, a budget warning and a chart fed by a JSON endpoint

## Run

```bash
python3 -m venv .venv
source .venv/bin/activate
pip install -r requirements.txt
python app.py               # web app on http://localhost:5000
python expense_tracker.py   # command-line version
```

## Files

- `app.py`: web app
- `expense_tracker.py`: command-line version, with a monthly summary
- `templates/index.html`: the page
