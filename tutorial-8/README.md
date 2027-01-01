# Tutorial 8

Object-Oriented Programming Tutorial 8 project.

This folder contains Tutorial 7's layered architecture plus JUnit 5 and Mockito tests:

- `DigitalProductTest` for price and discount rules
- `ProductServiceTest` using `@Mock`, `@InjectMocks`, `when`, `verify`, and `never`
- `InMemoryProductRepositoryTest` for real repository behavior
- `ProductControllerTest` using `@WebMvcTest` and `@MockitoBean`
- `TESTING-NOTES.md` with the LO4 testing justification

## Build and tests

Run `mvnw.cmd test` from this folder on Windows.

Run `mvnw.cmd test jacoco:report` to generate the JaCoCo coverage report.
