package com.example.pizzariafoodapp;

import java.util.List;

public class Order {
    private String orderId;
    private List<CartItem> items;

    public Order(String orderId, List<CartItem> items) {
        this.orderId = orderId;
        this.items = items;
    }

    public String getOrderId() {
        return orderId;
    }

    public List<CartItem> getItems() {
        return items;
    }
}
