package com.pizzalicious.models;

public abstract class Product {
    private final String name;

    protected Product(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public abstract double calculatePrice();
    public abstract String getDescription();
}
