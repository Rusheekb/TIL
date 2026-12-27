# Bro Code Python course

Practice projects from Bro Code's Python course on YouTube.

## Layout

Single-file projects sit at the top level. A project that needs extra files (a sound, a font, a word list, its own README) gets its own folder.

| Project | What it practises |
|---|---|
| `madlibs.py`, `calculator.py`, `weight_conversion.py`, `temperature_conversion.py` | Input, variables, arithmetic, `if`/`elif` |
| `shopping_cart.py`, `number_guess.py`, `rock_paper_scissors.py`, `dice_roller.py` | Loops, lists, the `random` module |
| `banking.py`, `slot_machine.py`, `encryption.py` | Functions, `while` menus, string manipulation |
| `countdown_timer.py` | `time.sleep`, formatting time |
| `hangman/` | Game loop, a word list kept in a separate module |
| `alarm_clock/` | `datetime`, playing a sound with `pygame` |
| `pyqt_radio_buttons.py` | PyQt5 widgets and stylesheets |
| `digital_clock/` | PyQt5 timers and a custom font |
| `stopwatch.py` | PyQt5 timers, buttons and layouts |
| `weather_app/` | PyQt5 + calling a REST API with `requests` (needs an API key, see its README) |

## Setup

One shared environment for every project. Needs Python 3.10 or newer (the weather app uses `match`).

```bash
cd python/bro-code-course
python3 -m venv .venv
source .venv/bin/activate
pip install -r requirements.txt
```

## Run

From this folder, with the environment active:

```bash
python calculator.py
python hangman/hangman.py
python digital_clock/digital_clock.py
```

Projects in a folder find their files (sound, font, word list) relative to their own script, so they also work when started from elsewhere.
