#!/bin/sh

# Gradle Wrapper POSIX script

# Resolve the project root
PROJECT_DIR=$(cd "$(dirname "$0")" && pwd)

WRAPPER_JAR="$PROJECT_DIR/gradle/wrapper/gradle-wrapper.jar"
WRAPPER_SHARED_JAR="$PROJECT_DIR/gradle/wrapper/gradle-wrapper-shared.jar"
WRAPPER_CLI_JAR="$PROJECT_DIR/gradle/wrapper/gradle-cli.jar"
WRAPPER_PROPERTIES="$PROJECT_DIR/gradle/wrapper/gradle-wrapper.properties"

if [ ! -f "$WRAPPER_JAR" ]; then
  echo "Missing $WRAPPER_JAR" >&2
  exit 1
fi

if [ ! -f "$WRAPPER_SHARED_JAR" ]; then
  echo "Missing $WRAPPER_SHARED_JAR" >&2
  exit 1
fi

if [ ! -f "$WRAPPER_CLI_JAR" ]; then
  echo "Missing $WRAPPER_CLI_JAR" >&2
  exit 1
fi

if [ ! -f "$WRAPPER_PROPERTIES" ]; then
  echo "Missing $WRAPPER_PROPERTIES" >&2
  exit 1
fi

JAVA_CMD=${JAVA_HOME:-}
if [ -n "$JAVA_CMD" ] && [ -x "$JAVA_CMD/bin/java" ]; then
  JAVA_EXEC="$JAVA_CMD/bin/java"
else
  JAVA_EXEC=$(command -v java || true)
fi

if [ -z "$JAVA_EXEC" ]; then
  echo "Java not found. Please set JAVA_HOME or ensure java is on PATH." >&2
  exit 1
fi

exec "$JAVA_EXEC" -classpath "$WRAPPER_JAR:$WRAPPER_SHARED_JAR:$WRAPPER_CLI_JAR" -Dorg.gradle.appname=gradlew -Dorg.gradle.wrapper.properties="$WRAPPER_PROPERTIES" org.gradle.wrapper.GradleWrapperMain "$@"
