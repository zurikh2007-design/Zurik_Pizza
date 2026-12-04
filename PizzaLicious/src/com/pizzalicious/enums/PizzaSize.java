package com.pizzalicious.enums;

public enum PizzaSize {
    PERSONAL(8, 8.50, 1.00, 0.50, 0.75, 0.30),
    MEDIUM(12, 12.00, 2.00, 1.00, 1.50, 0.60),
    LARGE(16, 16.50, 3.00, 1.50, 2.25, 0.90);

    private final int inches;
    private final double basePrice, meatPrice, extraMeatPrice, cheesePrice, extraCheesePrice;

    PizzaSize(int inches, double basePrice, double meatPrice, double extraMeatPrice,
              double cheesePrice, double extraCheesePrice) {
        this.inches = inches;
        this.basePrice = basePrice;
        this.meatPrice = meatPrice;
        this.extraMeatPrice = extraMeatPrice;
        this.cheesePrice = cheesePrice;
        this.extraCheesePrice = extraCheesePrice;
    }

    public int getInches() { return inches; }
    public double getBasePrice() { return basePrice; }
    public double getMeatPrice() { return meatPrice; }
    public double getExtraMeatPrice() { return extraMeatPrice; }
    public double getCheesePrice() { return cheesePrice; }
    public double getExtraCheesePrice() { return extraCheesePrice; }
}
