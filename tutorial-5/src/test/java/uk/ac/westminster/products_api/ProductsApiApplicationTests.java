package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class ProductsApiApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	void subclassesOverrideSummaryAndImplementDiscountable() {
		DigitalProduct digital = new DigitalProduct(
				1L, "E-book", 29.99, "/downloads/book.pdf", 4.2);
		PhysicalProduct physical = new PhysicalProduct(
				2L, "Monitor", 249.99, 5.4, "61cm x 41cm x 18cm");

		assertTrue(digital.getSummary().startsWith("Digital:"));
		assertTrue(physical.getSummary().startsWith("Physical:"));

		digital.applyDiscount(0.10);
		physical.applyDiscount(0.50);
		assertEquals(26.991, digital.getDiscountedPrice(), 0.001);
		assertEquals(199.992, physical.getDiscountedPrice(), 0.001);
	}
}
