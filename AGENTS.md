# Repository Guidelines

## Project Structure

This is a Leiningen Clojure project. Keep application namespaces under `src/code_art/`, tests under `test/code_art/`, and any checked-in static files under `resources/`. Generated sketch renders belong in `output/` and should not be committed.

## Development Commands

- `lein run` starts the Quil sketch.
- `lein repl` starts a project REPL; in Spacemacs, `M-x cider-jack-in` starts the Leiningen-backed REPL for the open project.
- `lein test` runs the test suite when tests are present.

Run commands from the repository root, where `project.clj` is located. Leiningen requires a working Java installation.

## Clojure Style

Use kebab-case for vars and namespaces, matching paths to namespace names (for example, `code-art.core` in `src/code_art/core.clj`). Indent forms consistently with two spaces, keep functions focused, and favor immutable data and pure functions for sketch logic. The Spacemacs Clojure layer runs `clj-kondo` linting.

## Changes and Commits

Keep commits focused and use short imperative subjects such as `Add seeded circle sketch`. Pull requests should describe the visible result and behavior, list manual verification steps, and include a screenshot when a visual change is central to the change.

## Configuration and Generated Files

Do not commit credentials, local editor state, Leiningen targets, or generated PNGs. Add reusable project configuration to `project.clj`; keep machine-specific settings out of the repository.
