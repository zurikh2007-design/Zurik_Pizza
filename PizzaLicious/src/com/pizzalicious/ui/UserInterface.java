package com.pizzalicious.ui;

import com.pizzalicious.data.ReceiptManager;
import com.pizzalicious.enums.*;
import com.pizzalicious.models.*;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;

public class UserInterface {
    private final Scanner scanner = new Scanner(System.in);
    private final ReceiptManager receiptManager = new ReceiptManager(Path.of("receipts"));

    public void run() {
        boolean running = true;
        while (running) {
            System.out.println("\\n====== PIZZA-LICIOUS ======");
            System.out.println("1. New Order");
            System.out.println("2. Exit");
            int choice = readInt("Choose: ", 1, 2);
            if (choice == 1) runOrder();
            else running = false;
        }
        System.out.println("Thank you for visiting PIZZA-LICIOUS!");
    }

    private void runOrder() {
        Order order = new Order();
        boolean ordering = true;
        while (ordering) {
            System.out.println("\\n========== ORDER MENU ==========");
            System.out.println("1. Add Pizza");
            System.out.println("2. Add Drink");
            System.out.println("3. Add Garlic Knots");
            System.out.println("4. Checkout");
            System.out.println("5. Cancel Order");
            order.display();
            int choice = readInt("Choose: ", 1, 5);
            switch (choice) {
                case 1 -> addPizza(order);
                case 2 -> addDrink(order);
                case 3 -> addGarlicKnots(order);
                case 4 -> {
                    if (order.isEmpty()) {
                        System.out.println("Your order is empty. Add a drink or garlic knots before checkout.");
                    } else {
                        order.display();
                        if (readYesNo("Confirm this order? (y/n): ")) {
                            try {
                                Path saved = receiptManager.saveReceipt(order);
                                System.out.println("Receipt saved to: " + saved.toAbsolutePath());
                            } catch (IOException e) {
                                System.out.println("Could not save receipt: " + e.getMessage());
                            }
                            ordering = false;
                        } else {
                            System.out.println("Checkout canceled. Your order is still open.");
                        }
                    }
                }
                case 5 -> {
                    if (readYesNo("Cancel and discard this order? (y/n): ")) {
                        System.out.println("Order canceled.");
                        ordering = false;
                    }
                }
            }
        }
    }

    private void addPizza(Order order) {
        System.out.println("\\nChoose pizza size:");
        PizzaSize size = chooseEnum(PizzaSize.values());
        System.out.println("\\nChoose crust:");
        CrustType crust = chooseEnum(CrustType.values());
        boolean stuffed = readYesNo("Stuffed crust? (y/n): ");
        Pizza pizza = new Pizza(size, crust, stuffed);

        boolean adding = true;
        while (adding) {
            System.out.println("\\nCustomize your pizza:");
            System.out.println("1. Add meat");
            System.out.println("2. Add cheese");
            System.out.println("3. Add regular topping");
            System.out.println("4. Add sauce");
            System.out.println("5. Finish pizza");
            int choice = readInt("Choose: ", 1, 5);
            switch (choice) {
                case 1 -> addTopping(pizza, ToppingCategory.MEAT,
                        new String[]{"Pepperoni", "Sausage", "Ham", "Bacon", "Chicken", "Meatball"});
                case 2 -> addTopping(pizza, ToppingCategory.CHEESE,
                        new String[]{"Mozzarella", "Parmesan", "Ricotta", "Goat cheese", "Buffalo"});
                case 3 -> addTopping(pizza, ToppingCategory.REGULAR,
                        new String[]{"Onions", "Mushrooms", "Bell peppers", "Olives", "Tomatoes",
                                "Spinach", "Basil", "Pineapple", "Anchovies"});
                case 4 -> {
                    String sauce = chooseString("Choose sauce:",
                            new String[]{"Marinara", "Alfredo", "Pesto", "BBQ", "Buffalo", "Olive oil"});
                    pizza.addSauce(sauce);
                    System.out.println(sauce + " added.");
                }
                case 5 -> adding = false;
            }
        }

        order.addItem(pizza, 1);
        System.out.printf("Pizza added. Pizza price: $%.2f%n", pizza.calculatePrice());
    }

    private void addTopping(Pizza pizza, ToppingCategory category, String[] choices) {
        String topping = chooseString("Choose topping:", choices);
        int portions = readInt("How many portions? (1 = regular, 2 = extra): ", 1, 10);
        pizza.addTopping(new Topping(topping, category, portions));
        System.out.println(topping + " added.");
    }

    private void addDrink(Order order) {
        System.out.println("\\nChoose drink size:");
        DrinkSize size = chooseEnum(DrinkSize.values());
        String flavor = readText("Enter drink flavor: ");
        Drink drink = new Drink(size, flavor);
        int quantity = readInt("How many drinks? ", 1, 99);
        order.addItem(drink, quantity);
        System.out.printf("%d %s drink(s) added.%n", quantity, size.name().toLowerCase());
    }

    private void addGarlicKnots(Order order) {
        int quantity = readInt("How many orders of garlic knots? ", 1, 99);
        order.addItem(new GarlicKnots(), quantity);
        System.out.printf("%d order(s) of garlic knots added.%n", quantity);
    }

    private <T extends Enum<T>> T chooseEnum(T[] values) {
        for (int i = 0; i < values.length; i++) {
            System.out.printf("%d. %s%n", i + 1, values[i].name().replace('_', ' '));
        }
        int choice = readInt("Choose: ", 1, values.length);
        return values[choice - 1];
    }

    private String chooseString(String prompt, String[] choices) {
        System.out.println(prompt);
        for (int i = 0; i < choices.length; i++) System.out.printf("%d. %s%n", i + 1, choices[i]);
        return choices[readInt("Choose: ", 1, choices.length) - 1];
    }

    private int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) return value;
            } catch (NumberFormatException ignored) { }
            System.out.printf("Enter a whole number from %d to %d.%n", min, max);
        }
    }

    private String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("Please enter a value.");
        }
    }

    private boolean readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String answer = scanner.nextLine().trim().toLowerCase();
            if (answer.equals("y") || answer.equals("yes")) return true;
            if (answer.equals("n") || answer.equals("no")) return false;
            System.out.println("Please enter y or n.");
        }
    }
}
