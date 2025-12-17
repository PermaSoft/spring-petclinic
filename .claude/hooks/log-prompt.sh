#!/bin/bash
# Hook script to log prompts with timestamp
# Receives JSON input via stdin with the prompt content

SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
LOG_FILE="$SCRIPT_DIR/../prompts.log"

# Read the JSON input from stdin
INPUT=$(cat)

# Extract the prompt from the JSON (the prompt is in the "prompt" field)
PROMPT=$(echo "$INPUT" | jq -r '.prompt // .message // .')

# Get current timestamp in ISO 8601 format
TIMESTAMP=$(date '+%Y-%m-%d %H:%M:%S')

# Append to log file with separator for readability
{
    echo "=== $TIMESTAMP ==="
    echo "$PROMPT"
    echo ""
} >> "$LOG_FILE"
