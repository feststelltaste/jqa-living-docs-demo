# jQAssistant Java & AsciiDoc Demo Project

This is a demonstration project showing how to integrate **jQAssistant (v2.0.0)** into a Maven Java project using **Java 17** and **AsciiDoc** rules/reporting.

It implements a "living documentation" approach, where architecture rules, constraints, and structural diagrams are defined directly in the project's documentation, and their validation status is automatically updated and rendered on each build.

---

## Features
1. **Living Documentation**: Architecture concepts and constraints are defined using Cypher queries inside [index.adoc](jqassistant/index.adoc).
2. **AsciiDoc Reporting**: Results are generated directly into an HTML report, including analysis summary tables and detailed query outputs.
3. **PlantUML Class Diagram**: A visual diagram is embedded directly inside the AsciiDoc report documenting the class layout.
4. **Modularity Compatibility**: Configured with `.mvn/jvm.config` to allow internal module access (`--add-opens`) on Java 17+.

---

## Project Structure
*   `src/main/java/com/demo/`:
    *   [ClassA.java](src/main/java/com/demo/ClassA.java): A simple class with a method `doSomething()`.
    *   [ClassB.java](src/main/java/com/demo/ClassB.java): A class that depends on `ClassA` through dependency injection.
*   [jqassistant/index.adoc](jqassistant/index.adoc): The main documentation file defining:
    *   Concepts to locate `ClassA`, `ClassB`, and their dependencies.
    *   A constraint ensuring `ClassB` must depend on `ClassA`.
    *   A PlantUML class diagram.
    *   Report macros (`jQA:Summary` and `jQA:Rules`) to render the analysis results.
*   [.jqassistant.yml](.jqassistant.yml): Declares the `jqassistant-asciidoc-report-plugin`.
*   [.mvn/jvm.config](.mvn/jvm.config): JVM settings allowing jQAssistant/Neo4j internals to run on modern Java runtimes.
*   [pom.xml](pom.xml): Maven coordinates, compiler settings (Java 17), and jQAssistant plugin configuration.

---

## How to Build and Run

To compile the codebase, scan the structural elements, execute Cypher checks, and generate the living document:

```bash
# Initialize SDKMAN and switch to Java 17
source ~/.sdkman/bin/sdkman-init.sh
sdk use java 17.0.18-tem

# Run the Maven verify phase
mvn clean verify
```

## Viewing the Generated Report
Once the build completes successfully, open the generated HTML report in your browser:

*   **[index.html](target/jqassistant/report/asciidoc/index.html)** (stored under `target/jqassistant/report/asciidoc/index.html`)

---

## Credits
This project was pair-programmed and generated in collaboration with **Antigravity** (running on **Gemini 3.5 Flash**), an agentic AI coding assistant designed by the Google DeepMind team.

