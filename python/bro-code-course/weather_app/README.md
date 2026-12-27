# Weather app (PyQt5)

A small desktop app: type a city and see its current temperature, conditions and a matching emoji. Data comes from the [OpenWeather](https://openweathermap.org/api) current weather API.

## What it covers

- Building a window with PyQt5 widgets, layouts and stylesheets
- Calling a REST API with `requests` and reading the JSON response
- Showing a clear message for each HTTP and network error
- Reading an API key from an environment variable instead of the code

## Run

Needs Python 3.10 or newer (it uses `match`) and a free OpenWeather API key.

Uses the course's shared environment (see [../README.md](../README.md)). From `bro-code-course/`:

```bash
source .venv/bin/activate
export OPENWEATHER_API_KEY="your-key"
python weather_app/weather_app.py
```
