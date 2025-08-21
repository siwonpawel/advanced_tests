#!/bin/bash

export test_jar="./build/libs/petstore-api-1.0-SNAPSHOT-test-all.jar"
export runner_jar="./junit-platform-console-standalone-1.13.4.jar"

#java --module-path \
#  "${test_jar}:${runner_jar}" \
#  -m org.junit.platform.console.standalone \
#  --select-module junit.main.tests

#java -jar "$runner_jar" \
#  --class-path "$test_jar" \
##  --scan-class-path \
#  --reports-dir build/test-results \
#  --fail-if-no-tests \
#  --details=flat \
##  --include-tag pets
##  --select-class=suites.PetsTestSuite
#  --select-class suites.PetsSearchByTagsTestSuite


java -jar "$runner_jar" \
  --class-path "$test_jar" \
  --reports-dir build/test-results \
  --fail-if-no-tests \
  --select-class suites.PetsSearchByTagsTestSuite