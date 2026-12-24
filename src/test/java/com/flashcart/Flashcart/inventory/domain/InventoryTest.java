package com.flashcart.Flashcart.inventory.domain;



import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class InventoryTest {

    @Test
    void shouldReserveAvailableStock() {

        Inventory inventory =
                new Inventory(UUID.randomUUID(), 100);

        inventory.reserve(20);

        assertEquals(
                80, inventory.getAvailableQuantity()
        );

        assertEquals(
                20, inventory.getReservedQuantity()
        );
    }

    @Test
    void shouldRejectInsufficientStock() {

        Inventory inventory =
                new Inventory(UUID.randomUUID(), 10);

        assertThrows(
                IllegalStateException.class,
                () -> inventory.reserve(11)
        );
    }

    @Test
    void shouldReleaseReservedStock() {

        Inventory inventory =
                new Inventory(UUID.randomUUID(), 100);

        inventory.reserve(20);
        inventory.release(10);

        assertEquals(
                90, inventory.getAvailableQuantity()
        );

        assertEquals(
                10, inventory.getReservedQuantity()
        );
    }

    @Test
    void shouldConfirmReservedStock() {

        Inventory inventory =
                new Inventory(UUID.randomUUID(), 100);

        inventory.reserve(20);
        inventory.confirm(20);

        assertEquals(
                80, inventory.getAvailableQuantity()
        );

        assertEquals(
                0, inventory.getReservedQuantity()
        );

        assertEquals(
                20, inventory.getSoldQuantity()
        );
    }
}