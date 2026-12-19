#!/bin/sh
# One-time setup: downloads Eclipse Temurin JDK 17 for Apple Silicon into ~/.word-practice/jdk-17
set -eu

JDK_HOME="${HOME}/.word-practice/jdk-17/Contents/Home"
if [ -x "${JDK_HOME}/bin/java" ]; then
  echo "JDK already installed:"
  "${JDK_HOME}/bin/java" -version
  exit 0
fi

ARCH="$(uname -m)"
case "${ARCH}" in
  arm64) ADOPTIUM_ARCH=aarch64 ;;
  x86_64) ADOPTIUM_ARCH=x64 ;;
  *)
    echo "Unsupported Mac architecture: ${ARCH}" >&2
    exit 1
    ;;
esac

DOWNLOAD_DIR="${HOME}/.word-practice/downloads"
ARCHIVE="${DOWNLOAD_DIR}/temurin-17-mac-${ADOPTIUM_ARCH}.tar.gz"
mkdir -p "${DOWNLOAD_DIR}"

echo "Downloading Temurin JDK 17 for macOS ${ADOPTIUM_ARCH}..."
curl -fL --retry 3 -o "${ARCHIVE}" \
  "https://api.adoptium.net/v3/binary/latest/17/ga/mac/${ADOPTIUM_ARCH}/jdk/hotspot/normal/eclipse?project=jdk"

EXTRACT_ROOT="${HOME}/.word-practice"
rm -rf "${EXTRACT_ROOT}/jdk-17"
mkdir -p "${EXTRACT_ROOT}"
tar -xzf "${ARCHIVE}" -C "${EXTRACT_ROOT}"
EXTRACTED="$(find "${EXTRACT_ROOT}" -maxdepth 1 -type d -name 'jdk-17*' | head -1)"
if [ -z "${EXTRACTED}" ]; then
  echo "JDK extract failed; see ${EXTRACT_ROOT}" >&2
  exit 1
fi
mv "${EXTRACTED}" "${EXTRACT_ROOT}/jdk-17"
echo "Installed to ${JDK_HOME}"
"${JDK_HOME}/bin/java" -version