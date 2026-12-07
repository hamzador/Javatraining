#!/usr/bin/env bash
# Compile tous les exercices (Java 17+), y compris sous-dossiers.
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/problems" && pwd)"

while IFS= read -r dir; do
  shopt -s nullglob
  files=("$dir"/*.java)
  shopt -u nullglob
  if ((${#files[@]} == 0)); then
    continue
  fi
  rel="${dir#"$ROOT"/}"
  echo "javac problems/$rel"
  javac "${files[@]}"
done < <(find "$ROOT" -type d | sort)

echo "OK — classes generees a cote des .java (ignorees par git)."
