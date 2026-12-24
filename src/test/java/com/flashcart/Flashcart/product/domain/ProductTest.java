package com.flashcart.Flashcart.product.domain;

import com.flashcart.Flashcart.common.domain.Money;
import org.junit.jupiter.api.Test;


import java.math.BigDecimal;
import java.time.Instant;
import java.util.Currency;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    private static final Currency USD = Currency.getInstance("USD");

    private Product newProduct() {
        return new Product("SKU-001", "Widget", "A fine widget",
                new Money(new BigDecimal("9.99"), USD));
    }

    @Test
    void shouldBeActiveByDefaultWithTimestampsSet() {
        Product product = newProduct();

        assertNotNull(product.getId());
        assertEquals("SKU-001", product.getSku());
        assertTrue(product.isActive());
        assertNotNull(product.getCreatedAt());
        assertEquals(product.getCreatedAt(), product.getUpdatedAt());
    }

    @Test
    void shouldRejectBlankNameAndSku() {
        Money price = new Money(new BigDecimal("1.00"), USD);

        assertThrows(IllegalArgumentException.class,
                () -> new Product(" ", "Widget", "desc", price));
        assertThrows(IllegalArgumentException.class,
                () -> new Product("SKU-1", "", "desc", price));
        assertThrows(IllegalArgumentException.class,
                () -> new Product(null, null, "desc", price));
    }

    @Test
    void shouldRejectNullAndInvalidPrice() {
        assertThrows(NullPointerException.class,
                () -> new Product("SKU-1", "Widget", "desc", null));
        assertThrows(IllegalArgumentException.class,
                () -> new Product("SKU-1", "Widget", "desc",
                        new Money(new BigDecimal("-1.00"), USD)));
    }

    @Test
    void shouldChangePriceAndUpdateTimestamp() throws InterruptedException {
        Product product = newProduct();
        Instant before = product.getUpdatedAt();

        Thread.sleep(2);
        product.changePrice(new Money(new BigDecimal("19.99"), USD));

        assertEquals(new BigDecimal("19.99"), product.getPrice().amount());
        assertTrue(product.getUpdatedAt().isAfter(before));
    }

    @Test
    void shouldRenameProductAndRejectBlank() throws InterruptedException {
        Product product = newProduct();
        Instant before = product.getUpdatedAt();

        Thread.sleep(2);
        product.rename("Super Widget");

        assertEquals("Super Widget", product.getName());
        assertTrue(product.getUpdatedAt().isAfter(before));

        assertThrows(IllegalArgumentException.class, () -> product.rename("  "));
    }

    @Test
    void shouldUpdateDescription() throws InterruptedException {
        Product product = newProduct();
        Instant before = product.getUpdatedAt();

        Thread.sleep(2);
        product.updateDescription("Updated description");

        assertEquals("Updated description", product.getDescription());
        assertTrue(product.getUpdatedAt().isAfter(before));
    }

    @Test
    void shouldToggleActiveStateAndUpdateTimestamp() throws InterruptedException {
        Product product = newProduct();
        Instant before = product.getUpdatedAt();

        Thread.sleep(2);
        product.deactivate();
        assertFalse(product.isActive());
        Instant afterDeactivate = product.getUpdatedAt();
        assertTrue(afterDeactivate.isAfter(before));

        Thread.sleep(2);
        product.activate();
        assertTrue(product.isActive());
        assertTrue(product.getUpdatedAt().isAfter(afterDeactivate));
    }

    @Test
    void shouldNotChangeTimestampWhenStateIsUnchanged() throws InterruptedException {
        Product product = newProduct();
        Instant initial = product.getUpdatedAt();

        Thread.sleep(2);
        product.activate();          // already active
        product.rename("Widget");    // same name
        product.updateDescription("A fine widget"); // same description

        assertEquals(initial, product.getUpdatedAt());
    }
    @Test
    void shouldChangePriceWhenCurrencyIsDifferent() {

        Money oldPrice = new Money(
                new BigDecimal("100"),
                Currency.getInstance("INR")
        );

        Money newPrice = new Money(
                new BigDecimal("100"),
                Currency.getInstance("USD")
        );

        Product product = new Product(
                "IPHONE-001",
                "iPhone",
                "Smartphone",
                oldPrice
        );

        product.changePrice(newPrice);

        assertEquals(newPrice, product.getPrice());
    }

}
