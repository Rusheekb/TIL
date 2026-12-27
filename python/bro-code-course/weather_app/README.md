# Weather app (PyQt5)

A small desktop app: type a city and see its current temperature, conditions and a matching emoji. Data comes from the [OpenWeather](https://openweathermap.org/api) current weather API.

## What it covers

- Building a window with PyQt5 widgets, layouts and stylesheets
- Calling a REST API with `requests` and reading the JSON response
- Showing a clear message for each HTTP and network error
- Reading an API key from an environment variable instead of the code

## Run

Needs Python 3.10 or newer (it uses `match`) and a free OpenWeather API key.

```bash
python3 -m venv .venv
source .venv/bin/activate
pip install -r requirements.txt
export OPENWEATHER_API_KEY="your-key"
python weather_app.py
```
