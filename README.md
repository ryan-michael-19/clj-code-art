# Code Art

A small Clojure creative-coding playground built with [Quil](https://github.com/quil/quil), a Clojure wrapper for Processing. The starter sketch creates a seeded field of colorful concentric circles.

## Requirements

- A Java Development Kit (JDK)
- Leiningen 2.x
- A graphical desktop session for the Quil window

Check the tools with `java -version` and `lein version`. This machine's Spacemacs setup has the Clojure layer and `clj-kondo` enabled, and offers to install Leiningen if it is missing. Leiningen's standard install instructions are at [leiningen.org](https://leiningen.org/).

## Run the Sketch

From the repository root, fetch dependencies and launch the sketch:

```sh
lein deps
lein run
```

The sketch window opens at 960 by 720 pixels. Press **R** to generate the next seeded composition. Press **S** to save a PNG under `output/`. The seed starts at `2026`; edit it in `src/code_art/core.clj` to choose a different starting image.

## Work in Spacemacs

Open `src/code_art/core.clj`. The configured Clojure layer provides CIDER and `clj-kondo`; run `M-x cider-jack-in` to start a Leiningen-backed REPL for this project. Evaluate forms as you edit, or use `lein run` in a terminal to launch the full sketch.

## Project Layout

- `project.clj` declares Clojure and Quil dependencies and the application entry point.
- `src/code_art/core.clj` contains the sketch and keyboard controls.
- `output/` is the destination for saved renders; PNG output is ignored by Git.

## License

No license has been selected yet.
# clj-code-art
