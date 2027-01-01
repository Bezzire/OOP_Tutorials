# Tutorial 4

Object-Oriented Programming Tutorial 4 project.

This folder contains the Tutorial 3 catalogue and service layer plus the Tutorial 4 inheritance hierarchy:

- `DigitalProduct extends Product`
- `PhysicalProduct extends Product`
- Both subclasses are stored in the same `List<Product>`
- `ProductService` seeds one digital and one physical product
- `docs/uml/product-hierarchy.puml` documents the inheritance arrows

## Build

Run `mvn test` from this folder.

## Product endpoints

- `GET /products`
- `GET /products/{id}`
- `POST /products`
- `DELETE /products/{id}`
- `GET /products/search?name=Lap`
