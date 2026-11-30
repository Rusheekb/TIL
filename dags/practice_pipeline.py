import logging
from datetime import datetime, timedelta

from airflow.sdk import DAG
from airflow.providers.standard.operators.python import PythonOperator

log = logging.getLogger(__name__)

def extract():
    aapl = {"ticker": "AAPL", "price": 190}
    nvda = {"ticker": "NVDA", "price": 150}
    tsla = {"ticker": "TSLA", "price": 400}

    return [aapl, nvda, tsla]

def transform(ti):
    rows = ti.xcom_pull(task_ids = "extract")
    transformed = [
        {
            "ticker": stock["ticker"], "price": stock["price"], "contract_value": stock["price"] * 100
        }
        for stock in rows
    ]
    return transformed

def load(ti):
    results = ti.xcom_pull(task_ids = "transform")
    log.info(results)

default_args = {
    "retries": 3,
    "retry_delay": timedelta(minutes = 5),
}

with DAG(
    dag_id = "practice",
    start_date = datetime(2026, 1, 1),
    schedule = "@daily",
    catchup = False,
    default_args = default_args,
) as dag:
    extract_task = PythonOperator(task_id = "extract", python_callable = extract)
    transform_task = PythonOperator(task_id = "transform", python_callable = transform)
    load_task = PythonOperator(task_id = "load", python_callable = load)

    extract_task >> transform_task >> load_task