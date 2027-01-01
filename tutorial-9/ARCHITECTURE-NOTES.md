# Layer audit

A — Pass. No controller references a repository.
B — Pass. ProductService contains no HTTP classes.
C — Pass. Controllers call one service method and contain no business-rule if statements.
D — Pass. ProductService throws ProductNotFoundException; GlobalExceptionHandler turns it into 404.
E — Pass. ProductService depends on ProductRepository, not InMemoryProductRepository.
F — Pass. Controllers and services use constructor injection; no field @Autowired or new ProductService.
G — Pass. Spring beans contain final collaborators only; InMemoryProductRepository's map is storage.

# Architecture rationale

## Architecture

The application uses a three-layer architecture. ProductController and CustomerController handle HTTP only, ProductService and CustomerService hold application rules and orchestration, and InMemoryProductRepository stores products behind ProductRepository. This separation keeps request handling, business behaviour and storage responsibilities visible in the package structure.

## Quality

Low coupling is achieved because ProductService depends on ProductRepository rather than InMemoryProductRepository. The repository interface is the boundary: a database implementation could replace the in-memory implementation without changing ProductService. High cohesion is preserved because each class has one job, and constructor injection makes every dependency explicit.

## Evidence

The sequence diagram in docs/diagrams/post-sequence.md shows POST /products moving through Controller, Service and Repository. The class diagram in docs/diagrams/class-diagram.md shows the layer dependencies and repository realisation. ProductServiceTest replaces the repository with a Mockito mock, while ProductControllerTest verifies HTTP 200 and 404 responses.

## Trade-off

InMemoryProductRepository is simple and keeps the scope on object-oriented design, but data is lost when the application stops and the map cannot scale across multiple instances. Moving to a database would require a new ProductRepository implementation, database configuration and transaction handling; ProductService and ProductController would not need to change.

# Coursework self-audit

LO1 — Done. Evidence: Product.java, DigitalProduct.java, PhysicalProduct.java, Discountable.java.
LO2 — Done. Evidence: ProductController.java, GlobalExceptionHandler.java, constructor injection.
LO3 — Done. Evidence: controller/service/repository packages, ARCHITECTURE-NOTES.md, Tutorial 8 tests.
LO4 — Done. Evidence: DESIGN-NOTES.md, TESTING-NOTES.md, this architecture rationale.
LO5 — Done. Evidence: docs/diagrams/class-diagram.md, post-sequence.md, Git history.

# Still to do

1. Add Swagger screenshots to a report appendix by 2027-01-05.
2. Review the assessment specification and confirm every T10/T11 submission detail by 2027-01-07.
3. Add a dated AI-use note to the report by 2027-01-09.
