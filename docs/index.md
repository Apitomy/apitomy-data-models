# Apitomy Data Models

A Java and TypeScript library for reading, writing, and manipulating OpenAPI, AsyncAPI,
OpenRPC, Arazzo, and JSON Schema documents using a rich, typed object model.

## Key Features

- **Multi-Spec Support** — OpenAPI 2.0, 3.0, 3.1, 3.2; AsyncAPI 2.x, 3.x; OpenRPC 1.x; Arazzo 1.0, 1.1; JSON Schema Draft 4–2020-12
- **Read & Write** — Parse from JSON or YAML, serialize back to any format
- **Validation** — Built-in validation engine with hundreds of spec-compliance rules
- **Visitor Pattern** — Powerful visitor and traverser patterns for querying and transforming
  document trees
- **Command Pattern** — Undo/redo-capable commands for all document mutations
- **Java & TypeScript** — Available on both Maven Central and npm with the same API surface

## Quick Links

- [Getting Started](getting-started.md) — Installation, Java and TypeScript quickstarts
- [User Guide](user-guide/index.md) — Reading & writing, visitors, validation, commands, and more
- [Examples](examples/index.md) — End-to-end use cases in Java and TypeScript
- [GitHub Repository](https://github.com/Apitomy/apitomy-data-models) — Source code and issues
- [Maven Central](https://central.sonatype.com/artifact/io.apitomy/apitomy-data-models) — Java
  releases
- [npm](https://www.npmjs.com/package/@apitomy/data-models) — TypeScript releases

## Installation

=== "Maven"

    ```xml
    <dependency>
        <groupId>io.apitomy</groupId>
        <artifactId>apitomy-data-models</artifactId>
        <version>{{ release_version }}</version>
    </dependency>
    ```

=== "Gradle"

    ```groovy
    implementation 'io.apitomy:apitomy-data-models:{{ release_version }}'
    ```

=== "npm"

    ```bash
    npm install {{ npm_package }}
    ```

## Community

All Apitomy projects are open source under the Apache License 2.0. We welcome contributions,
feedback, and ideas.

- **Issues**: Report bugs and request features on
  [GitHub Issues](https://github.com/Apitomy/apitomy-data-models/issues)
- **Contributing**: See the
  [Contributing Guide](https://github.com/Apitomy/apitomy-data-models/blob/main/CONTRIBUTING.md)
