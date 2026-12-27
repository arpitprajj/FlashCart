package com.flashcart.Flashcart.order.domain;

import com.flashcart.Flashcart.common.domain.Money;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class Order {

    private final UUID id;
    private final UUID userId;

    private final List<OrderItem> items;
    private final Money totalAmount;

    private final String notes;

    private OrderStatus status;

    private final Instant createdAt;
    private Instant updatedAt;

    private Order(Builder builder) {

        this.id = UUID.randomUUID();

        this.userId = Objects.requireNonNull(
                builder.userId
        );

        if (builder.items.isEmpty()) {
            throw new IllegalArgumentException(
                    "Order must contain at least one item"
            );
        }

        this.items = List.copyOf(builder.items);

        this.notes = builder.notes;

        this.totalAmount = calculateTotal(items);

        this.status = OrderStatus.CREATED;

        this.createdAt = Instant.now();
        this.updatedAt = createdAt;
    }

    private Money calculateTotal(
            List<OrderItem> items) {

        Money total = new Money(
                BigDecimal.ZERO,
                items.getFirst().unitPrice().currency()
        );

        for (OrderItem item : items) {

            total = total.add(item.subtotal());
        }

        return total;
    }

    public static Builder builder(UUID userId) {

        return new Builder(userId);
    }

    public static class Builder {

        private final UUID userId;

        private final List<OrderItem> items =
                new ArrayList<>();

        private String notes;

        private Builder(UUID userId) {

            this.userId =
                    Objects.requireNonNull(userId);
        }

        public Builder addItem(OrderItem item) {

            items.add(Objects.requireNonNull(item));

            return this;
        }

        public Builder notes(String notes) {

            this.notes = notes;

            return this;
        }

        public Order build() {

            return new Order(this);
        }
    }

    public UUID getId() {
        return id;
    }

    public UUID getUserId() {
        return userId;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public Money getTotalAmount() {
        return totalAmount;
    }

    public String getNotes() {
        return notes;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void markPendingPayment() {

        transition(
                OrderStatus.CREATED,
                OrderStatus.PENDING_PAYMENT
        );
    }

    public void confirm() {

        transition(
                OrderStatus.PENDING_PAYMENT,
                OrderStatus.CONFIRMED
        );
    }

    public void ship() {

        transition(
                OrderStatus.CONFIRMED,
                OrderStatus.SHIPPED
        );
    }

    public void deliver() {

        transition(
                OrderStatus.SHIPPED,
                OrderStatus.DELIVERED
        );
    }

    public void cancel() {

        if (status != OrderStatus.CREATED &&
                status != OrderStatus.PENDING_PAYMENT) {

            throw new IllegalStateException(
                    "Cannot cancel order in state: " + status
            );
        }

        this.status = OrderStatus.CANCELLED;

        touch();
    }

    private void transition(
            OrderStatus expected,
            OrderStatus target) {

        if (status != expected) {

            throw new IllegalStateException(
                    "Cannot transition from "
                            + status + " to " + target
            );
        }

        this.status = target;

        touch();
    }

    private void touch() {

        this.updatedAt = Instant.now();
    }
}