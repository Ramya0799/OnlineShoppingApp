package app;

import java.util.ArrayList;

public class Cart {
    private ArrayList<CartItem> items = new ArrayList<>();

    // Add item
    public void addItem(Product product, int quantity) {
        items.add(new CartItem(product, quantity));
    }

    // Display cart
    public void displayCart() {
        System.out.println("\n--- Cart Items ---");
        for (CartItem item : items) {
            item.displayItem();
        }
    }

    // Calculate total
    public double getTotalAmount() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getTotalPrice();
        }
        return total;
    }

    public ArrayList<CartItem> getItems() {
        return items;
    }
}