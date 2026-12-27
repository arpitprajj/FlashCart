package com.flashcart.Flashcart.order;

import com.flashcart.Flashcart.common.domain.Money;
import com.flashcart.Flashcart.order.domain.Order;
import com.flashcart.Flashcart.order.domain.OrderItem;
import com.flashcart.Flashcart.order.domain.OrderStatus;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OrderTest {

    private Order createOrder() {

        Money price = new Money(
                new BigDecimal("1000"),
                Currency.getInstance("INR")
        );

        return Order.builder(UUID.randomUUID())
                .addItem(new OrderItem(
                        UUID.randomUUID(),
                        2,
                        price
                ))
                .build();
    }

    @Test
    void shouldCalculateTotalAmount() {

        Order order = createOrder();

        Money expected = new Money(
                new BigDecimal("2000"),
                Currency.getInstance("INR")
        );

        assertEquals(
                expected,
                order.getTotalAmount()
        );
    }

    @Test
    void shouldCreateOrderWithCreatedStatus() {

        Order order = createOrder();

        assertEquals(
                OrderStatus.CREATED,
                order.getStatus()
        );
    }

    @Test
    void shouldConfirmPendingOrder() {

        Order order = createOrder();

        order.markPendingPayment();
        order.confirm();

        assertEquals(
                OrderStatus.CONFIRMED,
                order.getStatus()
        );
    }

    @Test
    void shouldRejectInvalidTransition() {

        Order order = createOrder();

        assertThrows(
                IllegalStateException.class,
                order::ship
        );
    }

    @Test
    void shouldRejectEmptyOrder() {

        assertThrows(
                IllegalArgumentException.class,
                () -> Order.builder(
                        UUID.randomUUID()
                ).build()
        );
    }

    @Test
    void shouldProtectOrderItems() {

        Order order = createOrder();

        assertThrows(
                UnsupportedOperationException.class,
                () -> order.getItems().clear()
        );
    }

    @Test
    void shouldRejectConfirmationAfterCancellation() {

        Order order = createOrder();

        order.markPendingPayment();
        order.cancel();

        assertThrows(
                IllegalStateException.class,
                order::confirm
        );
    }
}