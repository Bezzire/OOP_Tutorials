# Tutorial 9

Object-Oriented Programming Tutorial 9 project.

This folder contains the complete layered application, OpenAPI annotations, a layer audit, UML diagrams, architecture rationale, and testing notes.

## Architecture

- Controllers handle HTTP and use constructor injection.
- Services hold application rules and delegate storage.
- `InMemoryProductRepository` implements `ProductRepository`.
- `GlobalExceptionHandler` maps `ProductNotFoundException` to HTTP 404.

## Diagrams

- `docs/diagrams/class-diagram.md`
- `docs/diagrams/post-sequence.md`

## Build

Run `mvnw.cmd test` from this folder on Windows.
