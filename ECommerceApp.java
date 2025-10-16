import java.util.ArrayList;
import java.util.Scanner;
class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
    @Override
    public String toString() {
        return id + ". " + name + " - $" + price;
    }
}
class CartItem {
    Product product;
    int quantity;
    CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }
    double getTotalPrice() {
        return product.price * quantity;
    }
    @Override
    public String toString() {
        return product.name + " x " + quantity + " = $" + getTotalPrice();
    }
}
public class ECommerceApp {
    static ArrayList<Product> products = new ArrayList<>();
    static ArrayList<CartItem> cart = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        // Sample products
        products.add(new Product(1, "Laptop", 999.99));
        products.add(new Product(2, "Smartphone", 499.99));
        products.add(new Product(3, "Headphones", 79.99));
        products.add(new Product(4, "Smartwatch", 199.99));
        while (true) {
            System.out.println("\nE-Commerce Store");
            System.out.println("1. View Products");
            System.out.println("2. Add Product to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Checkout");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    viewProducts();
                    break;
                case 2:
                    addToCart();
                    break;
                case 3:
                    viewCart();
                    break;
                case 4:
                    checkout();
                    break;
                case 5:
                    System.out.println("Thank you for shopping!");
                    System.exit(0);
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
    static void viewProducts() {
        System.out.println("\nAvailable Products:");
        for (Product p : products) {
            System.out.println(p);
        }
    }
    static void addToCart() {
        viewProducts();
        System.out.print("Enter product ID to add to cart: ");
        int id = Integer.parseInt(scanner.nextLine());

        Product selectedProduct = null;
        for (Product p : products) {
            if (p.id == id) {
                selectedProduct = p;
                break;
            }
        }
        if (selectedProduct == null) {
            System.out.println("Product not found.");
            return;
        }

        System.out.print("Enter quantity: ");
        int qty = Integer.parseInt(scanner.nextLine());

        if (qty <= 0) {
            System.out.println("Quantity must be positive.");
            return;
        }
        for (CartItem item : cart) {
            if (item.product.id == id) {
                item.quantity += qty;
                System.out.println("Added " + qty + " more of " + selectedProduct.name + " to cart.");
                return;
            }
        }
        cart.add(new CartItem(selectedProduct, qty));
        System.out.println(qty + " x " + selectedProduct.name + " added to cart.");
    }
    static void viewCart() {
        if (cart.isEmpty()) {
            System.out.println("\nYour cart is empty.");
            return;
        }
        System.out.println("\nYour Cart:");
        double total = 0;
        for (CartItem item : cart) {
            System.out.println(item);
            total += item.getTotalPrice();
        }
        System.out.println("Total: $" + total);
    }
    static void checkout() {
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty. Add items before checkout.");
            return;
        }
        viewCart();
        System.out.print("Confirm checkout? (yes/no): ");
        String confirm = scanner.nextLine();
        if (confirm.equalsIgnoreCase("yes")) {
            System.out.println("Checkout successful! Total paid: $" + calculateTotal());
            cart.clear();
        } else {
            System.out.println("Checkout canceled.");
        }
    }
    static double calculateTotal() {
        double total = 0;
        for (CartItem item : cart) {
            total += item.getTotalPrice();
        }
        return total;
    }
}
