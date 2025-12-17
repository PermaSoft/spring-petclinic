# Claude Code Instructions for Spring PetClinic

> **Partial Disclosure Pattern:** This file is an index. Each section below contains a brief description - only read the linked file when the topic is relevant to the current task. Linked files may themselves link to deeper details using the same pattern.

---

## Application Functionalities

Product and supporting functionalities documented with business rules, use cases, and links to implementation.
→ [src/doc/functionalities.md](src/doc/functionalities.md)

---

## Auto-commit requirement

**IMPORTANT:** At the end of every task/prompt, you MUST commit all changes with a meaningful commit message that:
- Summarizes what was changed
- Explains why (based on the user's request)
- Follows conventional commit practices

This is a learning project - commits help track the evolution of changes and understand the reasoning behind each modification.

## Prompt logging

All prompts are automatically logged to `.claude/prompts.log` via a hook. This file is tracked in git to maintain history of AI interactions.
