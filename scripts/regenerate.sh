#!/usr/bin/env bash
# Regenerates src/main/kotlin/net/linkyhub/kotlin/{apis,models,infrastructure} and docs/ from the OpenAPI spec.
# Needs Node (npx) and a JDK 11+. LinkyHub.kt and the Gradle files are hand-written and kept.
set -euo pipefail
cd "$(dirname "$0")/.."
# Fetch the latest spec: the linkyhub-openapi repo first, the live API as a fallback.
curl -fsSL https://raw.githubusercontent.com/linky-hub/linkyhub-openapi/main/openapi.json -o spec/openapi.json \
  || curl -fsSL https://linkyhub.net/api/v3/openapi.json -o spec/openapi.json
tmp=$(mktemp -d); trap 'rm -rf "$tmp"' EXIT
node scripts/prepare-spec.js spec/openapi.json "$tmp/spec.json"
npx -y @openapitools/openapi-generator-cli generate -i "$tmp/spec.json" -g kotlin -o "$tmp/out" \
  --global-property apiTests=false,modelTests=false \
  --additional-properties=packageName=net.linkyhub.kotlin,library=jvm-okhttp4,serializationLibrary=moshi,hideGenerationTimestamp=true,omitGradleWrapper=true \
  --enum-name-mappings name=name_
src=src/main/kotlin/net/linkyhub/kotlin
mkdir -p "$src"
for d in apis models infrastructure; do rm -rf "$src/$d"; cp -R "$tmp/out/$src/$d" "$src/"; done
rm -rf docs && cp -R "$tmp/out/docs" docs
