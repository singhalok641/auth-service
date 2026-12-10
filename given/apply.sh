#!/bin/bash
# Puts the given plumbing in the user service.   bash given/apply.sh kafka
# Run it in the user service folder (the one that has pom.xml).
set -e
case "$1" in
  kafka) python3 given/kafka.py && mkdir -p src/main/java/com/scaler/userauthservice/config && cp given/KafkaConfig.java src/main/java/com/scaler/userauthservice/config/KafkaConfig.java && echo "ok: pom.xml, application.properties and config/KafkaConfig.java" ;;
  *) echo "usage: bash given/apply.sh kafka"; exit 1 ;;
esac
