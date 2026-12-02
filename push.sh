#!/usr/bin/env bash
set -e

git rev-parse --is-inside-work-tree >/dev/null 2>&1 || {
  echo "[ERROR] Not a Git repository."
  exit 1
}

if [ -z "$(git status --porcelain)" ]; then
  echo "[INFO] No changes to commit."
  exit 0
fi

read -r -p "Enter commit message (press Enter for default): " msg
if [ -z "$msg" ]; then
  msg="Update work on $(date '+%Y-%m-%d %H:%M')"
fi

git add .
git commit -m "$msg"
git push -u origin HEAD
echo "[SUCCESS] Pushed to GitHub."