#!/usr/bin/env bash

set -euo pipefail

mkdir -p ./keys
openssl genpkey \
  -algorithm RSA \
  -out keys/private.pem \
  -pkeyopt rsa_keygen_bits:2048
openssl rsa \
  -in keys/private.pem \
  -pubout \
  -out keys/public.pem
chmod 600 keys/private.pem
