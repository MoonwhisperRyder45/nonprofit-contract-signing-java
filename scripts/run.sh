#!/bin/sh
set -eu
build_dir=".build"
rm -rf "$build_dir"
mkdir -p "$build_dir"
javac -d "$build_dir" $(find src/main/java -name '*.java')
java -cp "$build_dir" example.nonprofit.ExampleApplication
