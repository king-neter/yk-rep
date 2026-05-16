#!/usr/bin/env bash
set -euo pipefail

APP_NAME="@project.artifactId@"
APP_JAR="@project.build.finalName@.war"

BIN_DIR="$(cd "$(dirname "$0")" && pwd)"
BASE_DIR="$(cd "${BIN_DIR}/.." && pwd)"
CONFIG_DIR="${BASE_DIR}/config/"
LOG_DIR="${BASE_DIR}/logs"
PID_FILE="${BASE_DIR}/server.pid"
LOG_FILE="${LOG_DIR}/${APP_NAME}.log"
LOG_CONFIG="${CONFIG_DIR}log4j2.xml"

JAVA_BIN="${JAVA_HOME:-}/bin/java"
if [[ ! -x "${JAVA_BIN}" ]]; then
  JAVA_BIN="java"
fi

JAVA_OPTS="${JAVA_OPTS:-"-Xms256m -Xmx2048m -XX:MetaspaceSize=64m -XX:MaxMetaspaceSize=256m"}"

pid() {
  if [[ -f "${PID_FILE}" ]]; then
    local current_pid
    current_pid="$(cat "${PID_FILE}")"
    if [[ -n "${current_pid}" ]] && kill -0 "${current_pid}" 2>/dev/null; then
      echo "${current_pid}"
    fi
  fi
}

start() {
  local current_pid
  current_pid="$(pid || true)"
  if [[ -n "${current_pid}" ]]; then
    echo "${APP_JAR} is already running, pid=${current_pid}"
    return 0
  fi

  mkdir -p "${LOG_DIR}"
  nohup "${JAVA_BIN}" ${JAVA_OPTS} -Duap.logging.path="${LOG_DIR}" -jar "${BASE_DIR}/${APP_JAR}" \
    --spring.config.location="file:${CONFIG_DIR}" \
    --logging.config="file:${LOG_CONFIG}" > "${LOG_FILE}" 2>&1 &
  echo $! > "${PID_FILE}"
  echo "${APP_JAR} started, pid=$(cat "${PID_FILE}")"
}

stop() {
  local current_pid
  current_pid="$(pid || true)"
  if [[ -z "${current_pid}" ]]; then
    echo "${APP_JAR} is not running"
    rm -f "${PID_FILE}"
    return 0
  fi

  kill "${current_pid}"
  rm -f "${PID_FILE}"
  echo "${APP_JAR} stopped"
}

status() {
  local current_pid
  current_pid="$(pid || true)"
  if [[ -n "${current_pid}" ]]; then
    echo "${APP_JAR} is running, pid=${current_pid}"
  else
    echo "${APP_JAR} is not running"
  fi
}

case "${1:-start}" in
  start)
    start
    ;;
  stop)
    stop
    ;;
  restart)
    stop
    start
    ;;
  status)
    status
    ;;
  *)
    echo "Usage: $0 {start|stop|restart|status}"
    exit 1
    ;;
esac
