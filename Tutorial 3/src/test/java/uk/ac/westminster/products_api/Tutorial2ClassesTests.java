package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class Tutorial2ClassesTests {

    @Test
    void productControllerReturnsEncapsulatedProduct() {
        ProductService service = new ProductService();
        Product product = service.addProduct(new Product(null, "Laptop", 999.99));

        assertEquals(1L, product.getId());
        assertEquals("Laptop", product.getName());
        assertEquals(999.99, product.getPrice());
    }

    @Test
    void customerControllerReturnsNestedAddress() {
        Customer customer = new CustomerController().getById(1L);
        Address address = customer.getAddress();

        assertEquals(1L, customer.getId());
        assertEquals("Ada Lovelace", customer.getName());
        assertEquals("ada@example.com", customer.getEmail());
        assertEquals("115 New Cavendish Street", address.getStreet());
        assertEquals("London", address.getCity());
        assertEquals("W1W 6UW", address.getPostcode());
    }

    @Test
    void customerKeepsItsAddressReference() {
        Address address = new Address("Street", "City", "Postcode");
        Customer customer = new Customer(2L, "Name", "email@example.com", address);

        assertSame(address, customer.getAddress());
    }
}
