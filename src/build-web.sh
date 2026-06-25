#!/usr/bin/env bash
# Compile Edge (J2ME port) and pack edge.jar for CheerpJ (place alongside index.html and serve over HTTP).
set -euo pipefail
ROOT="$(cd "$(dirname "$0")" && pwd)"
cd "$ROOT"
BUILD="build/classes"
rm -rf build
mkdir -p "$BUILD"

mapfile -t SRC < <(find . \( -path './build' -prune \) -o -name '*.java' -print | sort)
javac --release 17 -encoding UTF-8 -d "$BUILD" "${SRC[@]}"

cp -f boxal.inf zc-en-US.txt "$BUILD/" 2>/dev/null || true
if [[ -d "$ROOT/assets" ]]; then
  mkdir -p "$BUILD/assets"
  cp -rf "$ROOT/assets/." "$BUILD/assets/"
fi
mkdir -p "$BUILD/META-INF"
cp -f web-jar-manifest.mf "$BUILD/META-INF/MANIFEST.MF"

jar cfm "$ROOT/edge.jar" "$BUILD/META-INF/MANIFEST.MF" -C "$BUILD" .
rm -rf "$ROOT/build"
echo "Wrote $ROOT/edge.jar (serve this directory over HTTP with index.html)."
