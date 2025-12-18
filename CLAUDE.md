# Claude Code Instructions for Spring PetClinic

> **Partial Disclosure Pattern:** This file is an index. Each section below contains a brief description - only read the linked file when the topic is relevant to the current task. Linked files may themselves link to deeper details using the same pattern.

---

## Application Functionalities

Product and supporting functionalities documented with business rules, use cases, and links to implementation.
→ [src/doc/functionalities.md](src/doc/functionalities.md)

---

## Build, Test & Commit Workflow

**IMPORTANT:** At the end of every task/prompt that changes implementation, configuration, or technical files:

1. **Build & Test**: Run `./gradlew build` to compile and run all tests
2. **Fix Issues**: If build fails (formatting, tests, etc.), fix all issues
3. **Commit**: Commit all changes (including fixes and `.claude/prompts.log`) with a meaningful message that:
   - Summarizes what was changed
   - Explains why (based on the user's request)
   - Follows conventional commit practices

This is a learning project - commits help track the evolution of changes and understand the reasoning behind each modification.

## Prompt logging

All prompts are automatically logged to `.claude/prompts.log` via a hook. This file is tracked in git to maintain history of AI interactions.
