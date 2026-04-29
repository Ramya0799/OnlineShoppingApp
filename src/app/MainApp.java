package app;
import java.util.ArrayList;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Sample products
        ArrayList<Product> products = new ArrayList<>();
        products.add(new Product(1, "Laptop", 50000));
        products.add(new Product(2, "Phone", 20000));
        products.add(new Product(3, "Headphones", 2000));

        Cart cart = new Cart();

        while (true) {
            System.out.println("\n--- Online Shopping ---");
            System.out.println("1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Checkout");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\nAvailable Products:");
                    for (Product p : products) {
                        p.displayProduct();
                    }
                    break;

                case 2:
                    System.out.print("Enter product ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter quantity: ");
                    int qty = sc.nextInt();

                    for (Product p : products) {
                        if (p.getId() == id) {
                            cart.addItem(p, qty);
                            System.out.println("Added to cart!");
                        }
                    }
                    break;

                case 3:
                    cart.displayCart();
                    break;

                case 4:
                    Order order = new Order(cart.getItems(), cart.getTotalAmount());
                    order.displayOrder();
                    break;

                case 5:
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}