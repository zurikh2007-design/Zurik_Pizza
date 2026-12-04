package com.pizzalicious.models;

import com.pizzalicious.enums.CrustType;
import com.pizzalicious.enums.PizzaSize;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Pizza extends Product {
    private final PizzaSize size;
    private final CrustType crust;
    private final boolean stuffedCrust;
    private final List<Topping> toppings = new ArrayList<>();
    private final List<String> sauces = new ArrayList<>();

    public Pizza(PizzaSize size, CrustType crust, boolean stuffedCrust) {
        super("Pizza");
        this.size = size;
        this.crust = crust;
        this.stuffedCrust = stuffedCrust;
    }

    public PizzaSize getSize() { return size; }
    public CrustType getCrust() { return crust; }
    public boolean hasStuffedCrust() { return stuffedCrust; }
    public List<Topping> getToppings() { return List.copyOf(toppings); }
    public List<String> getSauces() { return List.copyOf(sauces); }

    public void addTopping(Topping topping) { toppings.add(topping); }
    public void addSauce(String sauce) {
        if (sauce != null && !sauce.isBlank() && !sauces.contains(sauce)) sauces.add(sauce);
    }

    @Override
    public double calculatePrice() {
        double total = size.getBasePrice();
        for (Topping topping : toppings) total += topping.calculatePrice(size);
        return total;
    }

    @Override
    public String getDescription() {
        String toppingText = toppings.isEmpty() ? "none" :
                toppings.stream().map(Topping::toString).collect(Collectors.joining(", "));
        String sauceText = sauces.isEmpty() ? "none" : String.join(", ", sauces);
        return size.getInches() + "-inch " + size.name().toLowerCase() +
                " pizza | " + crust.name().toLowerCase() + " crust" +
                (stuffedCrust ? " | stuffed crust" : "") +
                " | Toppings: " + toppingText + " | Sauces: " + sauceText;
    }
}
