package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import main.najah.code.Product;

@DisplayName("Product Tests")
public class ProductTest {

    @Test
    @DisplayName("Create valid product")
    void testCreateProduct() {
        Product product = new Product("Phone", 100);

        assertEquals("Phone", product.getName());
        assertEquals(100, product.getPrice());
    }

    @Test
    @DisplayName("Negative price should throw exception")
    void testNegativePrice() {
        assertThrows(IllegalArgumentException.class,
                () -> new Product("Bad Product", -10));
    }

    @ParameterizedTest
    @DisplayName("Apply valid discounts")
    @CsvSource({
        "100,10,90",
        "200,25,150",
        "50,50,25"
    })
    void testApplyDiscount(double price, double discount, double expected) {
        Product product = new Product("Item", price);

        product.applyDiscount(discount);

        assertEquals(discount, product.getDiscount());
        assertEquals(expected, product.getFinalPrice(), 0.01);
    }

    @Test
    @DisplayName("Invalid discount should throw exception")
    void testInvalidDiscount() {
        Product product = new Product("TV", 1000);

        assertThrows(IllegalArgumentException.class,
                () -> product.applyDiscount(60));

        assertThrows(IllegalArgumentException.class,
                () -> product.applyDiscount(-5));
    }
}