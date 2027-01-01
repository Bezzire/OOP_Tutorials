# Tutorial 5

Object-Oriented Programming Tutorial 5 project.

This folder contains the Tutorial 4 inheritance hierarchy plus Tutorial 5 polymorphism and abstraction:

- `Product` is abstract with abstract `getSummary()`
- `DigitalProduct` and `PhysicalProduct` override `getSummary()`
- Both subclasses implement `Discountable`
- `GET /products/summaries` returns one summary per product
- `docs/uml/product-hierarchy.puml` shows abstract class, interface, inheritance, and realisation

## Build

Run `mvn test` from this folder.

## Product endpoints

- `GET /products`
- `GET /products/{id}`
- `POST /products`
- `DELETE /products/{id}`
- `GET /products/search?name=Lap`
- `GET /products/summaries`
