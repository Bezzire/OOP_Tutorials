package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ProductServiceTests {

    @Test
    void addsAndFindsProducts() {
        ProductService service = new ProductService();

        Product laptop = service.addProduct(new Product(null, "Laptop", 899.99));
        Product mouse = service.addProduct(new Product(null, "Mouse", 24.99));

        assertEquals(1L, laptop.getId());
        assertEquals(2L, mouse.getId());
        assertEquals(2, service.getAllProducts().size());
        assertEquals("Laptop", service.getProductById(1L).orElseThrow().getName());
    }

    @Test
    void deletesAndSearchesProducts() {
        ProductService service = new ProductService();
        service.addProduct(new Product(null, "Laptop", 899.99));
        service.addProduct(new Product(null, "Laptop Case", 25.00));
        service.addProduct(new Product(null, "Mouse", 24.99));

        List<Product> matches = service.findByName("Lap");
        assertEquals(2, matches.size());

        service.deleteProduct(1L);
        assertTrue(service.getProductById(1L).isEmpty());
        assertEquals(2, service.getAllProducts().size());
    }
}
