package com.pizzalicious.models;

import com.pizzalicious.enums.PizzaSize;
import com.pizzalicious.enums.ToppingCategory;

public class Topping {
    private final String name;
    private final ToppingCategory category;
    private final int portions;

    public Topping(String name, ToppingCategory category, int portions) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Topping name is required.");
        if (portions < 1) throw new IllegalArgumentException("Portions must be at least 1.");
        this.name = name;
        this.category = category;
        this.portions = portions;
    }

    public String getName() { return name; }
    public ToppingCategory getCategory() { return category; }
    public int getPortions() { return portions; }

    public double calculatePrice(PizzaSize size) {
        return switch (category) {
            case MEAT -> size.getMeatPrice() + (portions - 1) * size.getExtraMeatPrice();
            case CHEESE -> size.getCheesePrice() + (portions - 1) * size.getExtraCheesePrice();
            case REGULAR -> 0.0;
        };
    }

    @Override
    public String toString() {
        return name + (portions > 1 ? " x" + portions : "");
    }
}
