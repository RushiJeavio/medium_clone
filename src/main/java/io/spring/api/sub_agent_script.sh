#!/bin/bash

# Define our log file
LOG_FILE="script_debug.log"

# Clear out any old log file and start fresh
echo "--- Starting Script ---" > "$LOG_FILE"

# Step 0: Check for the Java file
if [ ! -f "FollowsApi.java" ]; then
    echo "ERROR: FollowsApi.java not found in the current directory!" >> "$LOG_FILE"
    exit 1
fi

echo "File found. Running Step 1 (Generating Interface)..." >> "$LOG_FILE"

# Step 1: Generate JSON and write it directly to 'interface.json'
# We append any errors (2>>) to our log file.
cat FollowsApi.java | claude -p 'Read the provided Java code and output a JSON interface definition with all public methods and their signatures' > interface.json 2>> "$LOG_FILE"

# Check if the JSON file actually has content
if [ ! -s "interface.json" ]; then
    echo "ERROR: interface.json is empty. The claude CLI tool failed at Step 1." >> "$LOG_FILE"
    exit 1
fi

echo "Step 1 complete. Running Step 2 (Generating Tests)..." >> "$LOG_FILE"

# Step 2: Read from 'interface.json' and write tests directly to a new Java file
cat interface.json | claude -p 'Given this JSON interface, write missing unit tests. Output the test code.' > FollowsApiTest.java 2>> "$LOG_FILE"

echo "--- Script Complete. Check FollowsApiTest.java for your tests! ---" >> "$LOG_FILE"