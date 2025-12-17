#!/bin/bash
# Hook script to log Claude's questions and user answers
# Receives JSON input via stdin with tool_input (question) and tool_response (answer)

SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
LOG_FILE="$SCRIPT_DIR/../prompts.log"

# Read the JSON input from stdin
INPUT=$(cat)

# Extract question and answer from the JSON
QUESTION=$(echo "$INPUT" | jq -r '.tool_input.questions[0].question // "unknown question"')
ANSWER=$(echo "$INPUT" | jq -r '.tool_response.answers // .tool_response // "no answer"')

# Get current timestamp
TIMESTAMP=$(date '+%Y-%m-%d %H:%M:%S')

# Append to log file
{
    echo "=== $TIMESTAMP [Q&A] ==="
    echo "Q: $QUESTION"
    echo "A: $ANSWER"
    echo ""
} >> "$LOG_FILE"
