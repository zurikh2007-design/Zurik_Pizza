package com.pizzalicious.models;

public class GarlicKnots extends Product {
    private static final double PRICE = 1.50;

    public GarlicKnots() { super("Garlic Knots"); }

    @Override
    public double calculatePrice() { return PRICE; }

    @Override
    public String getDescription() { return "Garlic Knots"; }
}
