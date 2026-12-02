#!/bin/bash
set -e
mkdir -p out
javac -d out $(find src -name "*.java")
java -cp out vault.Main "$@"