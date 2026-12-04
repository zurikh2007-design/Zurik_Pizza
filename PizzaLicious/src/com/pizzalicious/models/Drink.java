package com.pizzalicious.models;

import com.pizzalicious.enums.DrinkSize;

public class Drink extends Product {
    private final DrinkSize size;
    private final String flavor;

    public Drink(DrinkSize size, String flavor) {
        super("Drink");
        if (flavor == null || flavor.isBlank()) throw new IllegalArgumentException("Drink flavor is required.");
        this.size = size;
        this.flavor = flavor.trim();
    }

    public DrinkSize getSize() { return size; }
    public String getFlavor() { return flavor; }

    @Override
    public double calculatePrice() { return size.getPrice(); }

    @Override
    public String getDescription() {
        return size.name().toLowerCase() + " " + flavor;
    }
}
