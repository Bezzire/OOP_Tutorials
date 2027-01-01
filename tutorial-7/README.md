# Tutorial 7

Object-Oriented Programming Tutorial 7 project.

This folder contains constructor injection, a repository interface, an in-memory repository, custom exception handling, UML, and design notes.

## Architecture

- `ProductController` receives `ProductService` through its constructor.
- `ProductService` receives `ProductRepository` through its constructor.
- `InMemoryProductRepository` implements `ProductRepository` and owns product storage.
- `GlobalExceptionHandler` maps `ProductNotFoundException` to HTTP 404.

## Build

Run `mvn test` from this folder.
