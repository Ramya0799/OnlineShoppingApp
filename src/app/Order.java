package app;

import java.util.ArrayList;

public class Order {
    private ArrayList<CartItem> items;
    private double totalAmount;

    public Order(ArrayList<CartItem> items, double totalAmount) {
        this.items = items;
        this.totalAmount = totalAmount;
    }

    public void displayOrder() {
        System.out.println("\n=== Order Details ===");
        for (CartItem item : items) {
            item.displayItem();
        }
        System.out.println("Total Amount: ₹" + totalAmount);
        System.out.println("Order placed successfully!");
    }
}