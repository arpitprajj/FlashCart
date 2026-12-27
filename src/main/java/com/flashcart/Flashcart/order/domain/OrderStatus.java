package com.flashcart.Flashcart.order.domain;

public enum OrderStatus {

    CREATED,
    PENDING_PAYMENT,
    CONFIRMED,
    CANCELLED,
    SHIPPED,
    DELIVERED
}