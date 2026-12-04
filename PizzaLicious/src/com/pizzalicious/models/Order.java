package com.pizzalicious.models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {
    private final List<OrderItem> items = new ArrayList<>();

    // Newest item appears first in the order.
    public void addItem(Product product, int quantity) {
        items.add(0, new OrderItem(product, quantity));
    }

    public boolean isEmpty() { return items.isEmpty(); }
    public List<OrderItem> getItems() { return Collections.unmodifiableList(items); }

    public double calculateTotal() {
        double total = 0;
        for (OrderItem item : items) total += item.calculateSubtotal();
        return total;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Your order is empty.");
            return;
        }
        System.out.println("\\n========== YOUR ORDER ==========");
        int number = 1;
        for (OrderItem item : items) {
            System.out.printf("%d. %s%n", number++, item.getProduct().getDescription());
            System.out.printf("   Quantity: %d | Each: $%.2f | Subtotal: $%.2f%n",
                    item.getQuantity(), item.getProduct().calculatePrice(), item.calculateSubtotal());
        }
        System.out.println("--------------------------------");
        System.out.printf("TOTAL: $%.2f%n", calculateTotal());
        System.out.println("================================");
    }
}
