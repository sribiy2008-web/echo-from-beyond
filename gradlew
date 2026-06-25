#!/usr/bin/env sh
# Lightweight launcher for this generated project. If you want the official wrapper,
# copy gradle/wrapper + gradlew files from Forge 1.16.5 MDK 36.2.42.
if command -v gradle >/dev/null 2>&1; then
  exec gradle "$@"
fi
echo "Gradle is not installed and the official wrapper JAR is not included in this generated ZIP." >&2
echo "Install Gradle or copy the official Forge MDK gradle wrapper, then run: ./gradlew build" >&2
exit 1
