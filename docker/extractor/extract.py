import os
import sys
import logging
import random

logging.basicConfig(
    level=logging.INFO,
    format="%(asctime)s %(levelname)s %(message)s")


def main():
    # Never log the key itself - only whether it was provided.
    if os.environ.get("API_KEY"):
        logging.info("API_KEY is set")
    else:
        logging.warning("API_KEY is not set")

    raw = os.environ.get("TICKERS", "AAPL,MSFT")
    tickers = [t.strip() for t in raw.split(",") if t.strip()]

    if not tickers:
        logging.error("TICKERS is empty; set it to something like AAPL,MSFT")
        sys.exit(1)

    for ticker in tickers:
        price = random.uniform(100, 500)
        logging.info(f"{ticker}: {price:.2f}")


if __name__ == "__main__":
    main()
