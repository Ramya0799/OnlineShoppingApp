package app;

public class CartItem {
    private Product product;
    private int quantity;

    // Constructor
    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return product.getPrice() * quantity;
    }

    public void displayItem() {
        System.out.println(product.getName() + " x " + quantity +
                " = ₹" + getTotalPrice());
    }
}