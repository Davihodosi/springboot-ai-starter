#!/bin/sh
# Minimal Maven Wrapper bootstrap. Downloads the official wrapper JAR on first run.
set -eu
ROOT_DIR="$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)"
WRAPPER_DIR="$ROOT_DIR/.mvn/wrapper"
WRAPPER_JAR="$WRAPPER_DIR/maven-wrapper.jar"
PROPERTIES="$WRAPPER_DIR/maven-wrapper.properties"

if [ ! -f "$WRAPPER_JAR" ]; then
  mkdir -p "$WRAPPER_DIR"
  URL="$(sed -n 's/^wrapperUrl=//p' "$PROPERTIES" | head -n 1)"
  if [ -z "$URL" ]; then echo "wrapperUrl is missing from $PROPERTIES" >&2; exit 1; fi
  if command -v curl >/dev/null 2>&1; then
    curl -fsSL "$URL" -o "$WRAPPER_JAR"
  elif command -v wget >/dev/null 2>&1; then
    wget -q "$URL" -O "$WRAPPER_JAR"
  else
    echo "curl or wget is required to bootstrap Maven Wrapper" >&2; exit 1
  fi
fi

exec java \
  -Dmaven.multiModuleProjectDirectory="$ROOT_DIR" \
  -classpath "$WRAPPER_JAR" \
  org.apache.maven.wrapper.MavenWrapperMain "$@"
