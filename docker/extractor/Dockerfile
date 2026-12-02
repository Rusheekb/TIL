FROM python:3.12.8-slim

WORKDIR /app

COPY requirements.txt .

RUN pip install --no-cache-dir -r requirements.txt

COPY extract.py .

RUN useradd --create-home appuser

USER appuser

CMD ["python", "extract.py"]