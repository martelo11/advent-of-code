# Advent of Code Solutions

Personal solutions for [Advent of Code](https://adventofcode.com), written in Java and Groovy.

## Running the tests

```bash
mvn test
```

## Authentication

Puzzle inputs are personalized. The tests download inputs directly from Advent of Code and cache them under `target/aoc-inputs/`. Set your session cookie before running tests:

```bash
export AOC_SESSION="your-advent-of-code-session-cookie"
mvn test
```

> Keep your session cookie private. Do not commit it to the repository.

To get your session cookie, log in to https://adventofcode.com, open your browser's developer tools, and copy the value of the `session` cookie.

## Project structure

- `src/test/java/de/martelo/aoc/` — Java solutions
- `src/test/groovy/de/martelo/aoc/` — Groovy solutions
- `src/test/java/de/martelo/aoc/AocInput.java` — helper that fetches and caches puzzle inputs

Puzzle inputs are not committed to this repository.
