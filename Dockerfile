FROM ghcr.io/postgresml/postgresml:2.10.0

# === HuggingFace / SSL Fixes ===
ENV CURL_CA_BUNDLE=""
ENV REQUESTS_CA_BUNDLE=""
ENV HF_HUB_DISABLE_SSL_VERIFICATION="1"
ENV HF_HUB_OFFLINE="0"

# Optional, explizit
ENV TRANSFORMERS_CACHE=/var/lib/postgresql/.cache/huggingface
ENV HF_HOME=/var/lib/postgresql/.cache/huggingface