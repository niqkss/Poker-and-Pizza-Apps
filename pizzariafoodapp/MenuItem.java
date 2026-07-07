package com.example.pizzariafoodapp;

public class MenuItem {
    private String name;
    private double basePrice;
    private int imageResId;

    public MenuItem(String name, double basePrice, int imageResId) {
        this.name = name;
        this.basePrice = basePrice;
        this.imageResId = imageResId;
    }

    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public int getImageResId() {
        return imageResId;
    }
}