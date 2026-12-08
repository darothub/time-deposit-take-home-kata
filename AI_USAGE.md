# AI usage

## Agent setup

Claude Code running in the terminal on my machine, working directly in this repository. I drove it with prompts one task at a time and reviewed each change before keeping it. It ran the build, the app and `curl` checks only after I approved the commands.

An orgkit session sat in front of the agent. It supplied project context, delegated work to Claude agents running on more than one model, and staged proposed file changes for my review before they were applied.

### Agents in each turn

Every turn of the session ran the same chain of named agents. Each one is a separate `claude` call, and orgkit logs them in `agents.jsonl` as `agent` (step):

1. `rephrase` (reword), Haiku, low effort. Restates my request as a question one turn can answer, and turns orders into "answer and propose commands for approval".
2. `conventions` (study), Sonnet, medium effort. Reads the checkout and writes the project profile (layering, naming, reusable pieces). It ran only when that profile was missing or stale, not on every turn.
3. `analyst` (answer), Sonnet, medium effort. Reads the code, writes the answer with `file:line` citations, drafts proposed files into a staging folder and proposes commands.
4. `suggest-check` (suggest), Haiku, low effort. Filters the follow-up prompts offered after the answer, keeping only the useful ones.
5. `plain`, Haiku, low effort. Rewrites the answer in everyday language with no file names or jargon. It runs alongside `suggest-check`.

I approved every proposed file and command before it touched the repository.

## Order of work

1. Read the README and explain the existing `TimeDepositCalculator`, leaving it unchanged.
2. Scaffold the Spring Boot hexagonal layers: domain, application service and ports, web and persistence adapters.
3. Write the Flyway migration and the PostgreSQL persistence.
4. Write the tests, asserting literal expected values.
5. Add the Dockerfile and Docker Compose, then check the running stack with `curl`.
6. Write `ASSUMPTIONS.md` and this file.

## Models

- Claude Sonnet 5.5 (`claude-sonnet-5-5`): the main agent, and the `analyst` and `conventions` agents.
- Claude Haiku (a smaller, cheaper model): the `rephrase`, `suggest-check` and `plain` agents. The usage report truncates the exact version, so confirm it before submitting.

## Cost

Approximately USD 2.58 in total for session 20261208-170022, per the usage report.

| Model | Cost (USD) |
|---|---|
| Claude Sonnet (claude / claude-sonnet-…) | 2.48 |
| Claude Haiku (claude / claude-haiku-…) | 0.10 |
| Sonnet, request entries | 0.00 |
| Haiku, request entries | 0.00 |
