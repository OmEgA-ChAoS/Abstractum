#!/usr/bin/env bash
set -euo pipefail

# Helper script explaining how to create a persistent Android release keystore
# and configure GitHub Actions secrets for seamless in-place updates.
# NEVER commit *.jks or *.keystore files to the repository!

REPO="${1:-OmEgA-ChAoS/Abstractum}"
KEYSTORE_PATH="${HOME}/.android/abstractum-release.jks"
ALIAS="abstractum"

cat <<EOF
=== Abstractum Persistent Release Signing Setup ===

Android requires every update to the same package (dev.abstractum.iconpack)
to be signed with the EXACT SAME keystore.

1. Generate a private keystore locally (back this file up safely!):
   keytool -genkey -v \\
     -keystore "${KEYSTORE_PATH}" \\
     -alias "${ALIAS}" \\
     -keyalg RSA -keysize 2048 -validity 10000

2. Store the four secrets in GitHub (${REPO} -> Settings -> Secrets -> Actions):
   base64 -w 0 "${KEYSTORE_PATH}" | gh secret set RELEASE_KEYSTORE_BASE64 -R "${REPO}"
   gh secret set RELEASE_KEY_ALIAS -R "${REPO}" --body "${ALIAS}"
   gh secret set RELEASE_STORE_PASSWORD -R "${REPO}"
   gh secret set RELEASE_KEY_PASSWORD -R "${REPO}"

3. Re-run Build & Release on main. The workflow will sign every future release
   with your persistent key and publish Abstractum-v1.2.1.apk cleanly.

EOF
