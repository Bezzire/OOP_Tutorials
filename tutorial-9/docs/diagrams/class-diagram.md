```mermaid
classDiagram
    class Product {
        <<abstract>>
        -Long id
        -String name
        -double price
        +getSummary() String
    }
    class DigitalProduct {
        -String downloadUrl
        -double fileSizeMB
        +getSummary() String
    }
    class PhysicalProduct {
        -double weightKg
        -String dimensions
        +getSummary() String
    }
    class Discountable {
        <<interface>>
        +applyDiscount(double) void
        +getDiscountedPrice() double
    }
    class ProductController {
        -ProductService productService
        +addProduct(DigitalProduct) Product
    }
    class CustomerController {
        -CustomerService customerService
        +getById(Long) Customer
    }
    class ProductService {
        -ProductRepository repository
        +addProduct(Product) Product
        +getProductById(Long) Product
    }
    class CustomerService {
        +getById(Long) Customer
    }
    class ProductRepository {
        <<interface>>
        +findAll() List~Product~
        +findById(Long) Optional~Product~
        +save(Product) Product
        +delete(Long) void
    }
    class InMemoryProductRepository {
        -Map~Long,Product~ store
        -Long nextId
    }
    class GlobalExceptionHandler {
        +handleNotFound(ProductNotFoundException) ResponseEntity
    }
    class ProductNotFoundException {
        +ProductNotFoundException(Long)
    }

    Product <|-- DigitalProduct
    Product <|-- PhysicalProduct
    Discountable <|.. DigitalProduct
    Discountable <|.. PhysicalProduct
    ProductRepository <|.. InMemoryProductRepository
    ProductController --> ProductService
    CustomerController --> CustomerService
    ProductService --> ProductRepository
    ProductService ..> ProductNotFoundException : throws
    GlobalExceptionHandler ..> ProductNotFoundException : handles
```
