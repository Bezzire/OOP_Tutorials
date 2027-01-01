Modularity is applied through the `ProductRepository` interface in `repository/ProductRepository.java`, which separates storage contracts from business rules.
Testability now allows a test to construct `ProductService` with a fake `ProductRepository`, which field injection and a service-owned list did not permit cleanly.
The database swap test would change `InMemoryProductRepository` or add a database implementation, while `ProductService`, `ProductController`, and `ProductRepository` would remain unchanged.
