#!/usr/bin/env bash
# Compile into a class output directory so package names map to folders (defpackage/CGame.class).
set -euo pipefail
ROOT="$(cd "$(dirname "$0")" && pwd)"
cd "$ROOT"
OUT="${ROOT}/classes"
mkdir -p "$OUT"
mapfile -t SRC < <(find . \( -path './build' -prune \) -o \( -path './classes' -prune \) -o -name '*.java' -print | sort)
javac --release 17 -encoding UTF-8 -d "$OUT" "${SRC[@]}"
# Classpath resources: JAR layout uses /name and /assets/name (see CGame.b, Image.createImage).
if [[ -d "$ROOT/assets" ]]; then
  mkdir -p "$OUT/assets"
  cp -rf "$ROOT/assets/." "$OUT/assets/"
fi
cp -f "$ROOT/boxal.inf" "$ROOT/zc-en-US.txt" "$OUT/" 2>/dev/null || true
java -cp "$OUT" Edge
