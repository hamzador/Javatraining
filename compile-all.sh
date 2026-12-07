#!/usr/bin/env bash
# Compile tous les exercices (Java 17+).
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/problems" && pwd)"

for dir in arrays strings linkedlist trees stacks search dp graphs design java; do
  echo "javac problems/$dir"
  javac "$ROOT/$dir"/*.java
done
echo "OK — classes generees a cote des .java (ignorees par git)."
