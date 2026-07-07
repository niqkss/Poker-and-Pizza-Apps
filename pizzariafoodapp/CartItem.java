package com.example.pizzariafoodapp;

import java.util.HashMap;
import java.util.Map;

public class CartItem {
    private String pizzaName;
    private String size;
    private double totalPrice;

    public CartItem(String pizzaName, String size, double totalPrice, int finalImageResId) {
        this.pizzaName = pizzaName;
        this.size = size;
        this.totalPrice = totalPrice;
    }

    public String getPizzaName() {
        return pizzaName;
    }

    public String getSize() {
        return size;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    // Convert CartItem to a Map for Firebase
    public Map<String, Object> toMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("pizzaName", pizzaName);
        map.put("size", size);
        map.put("totalPrice", totalPrice);
        return map;
    }
}