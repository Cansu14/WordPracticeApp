#!/bin/sh
set -eu

if [ "${OVERRIDE_KOTLIN_BUILD_IDE_SUPPORTED:-}" = "YES" ]; then
  echo 'Skipping Gradle: OVERRIDE_KOTLIN_BUILD_IDE_SUPPORTED=YES'
  exit 0
fi

resolve_java_home() {
  if [ -n "${JAVA_HOME:-}" ] && [ -x "${JAVA_HOME}/bin/java" ]; then
    echo "${JAVA_HOME}"
    return 0
  fi

  if command -v /usr/libexec/java_home >/dev/null 2>&1; then
    java_home=$(/usr/libexec/java_home 2>/dev/null || true)
    if [ -n "${java_home}" ] && [ -x "${java_home}/bin/java" ]; then
      echo "${java_home}"
      return 0
    fi
  fi

  for candidate in \
    "${HOME}/.word-practice/jdk-17/Contents/Home" \
    "/Applications/Android Studio.app/Contents/jbr/Contents/Home" \
    "/Applications/Android Studio Preview.app/Contents/jbr/Contents/Home" \
    "/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home" \
    "/opt/homebrew/opt/openjdk@21/libexec/openjdk.jdk/Contents/Home" \
    "/usr/local/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home"
  do
    if [ -x "${candidate}/bin/java" ]; then
      echo "${candidate}"
      return 0
    fi
  done

  return 1
}

if resolved=$(resolve_java_home); then
  export JAVA_HOME="${resolved}"
  export PATH="${JAVA_HOME}/bin:${PATH}"
else
  echo 'error: Java Runtime (JDK 17+) is required to compile the shared Kotlin framework.' >&2
  echo 'Install one of:' >&2
  echo '  • Eclipse Temurin 17: https://adoptium.net/temurin/releases/?version=17' >&2
  echo '  • Android Studio (includes a bundled JBR), then rebuild' >&2
  echo 'Or set JAVA_HOME in iosApp/Configuration/Config.xcconfig' >&2
  exit 1
fi

cd "${SRCROOT}/.."
./gradlew :shared:embedAndSignAppleFrameworkForXcode