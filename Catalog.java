// ============================================================
// Product + Catalog
// This is plain data setup, not a design pattern. It exists so
// the customer PICKS from a fixed list of products (with fixed
// prices) instead of typing item names and prices by hand.
// Products are grouped into categories like "Automotive".
// ============================================================

import java.util.ArrayList;
import java.util.List;

public class Catalog {
    static class Product {
        int id;
        String name;
        double price;
        String category;
        Product(int id, String name, double price, String category) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.category = category;
        }
        public String toString() {
            return id + ". " + name + " - rs" + String.format("%.2f", price);
        }
    }
    private static List<Product> products = new ArrayList<>();
    static {
        // Automotive
        products.add(new Product(1, "Car Battery", 120.00, "Automotive"));
        products.add(new Product(2, "Engine Oil (5L)", 35.50, "Automotive"));
        products.add(new Product(3, "Tire", 80.00, "Automotive"));
        products.add(new Product(4, "Car Air Freshener", 4.99, "Automotive"));

        // Electronics
        products.add(new Product(5, "Wireless Mouse", 15.99, "Electronics"));
        products.add(new Product(6, "Bluetooth Headphones", 45.00, "Electronics"));
        products.add(new Product(7, "USB-C Charger", 12.50, "Electronics"));
        products.add(new Product(8, "Smart Watch", 99.99, "Electronics"));

        // Groceries
        products.add(new Product(9, "Rice (5kg)", 8.00, "Groceries"));
        products.add(new Product(10, "Cooking Oil (1L)", 3.50, "Groceries"));
        products.add(new Product(11, "Green Tea Box", 6.25, "Groceries"));

        // Clothing
        products.add(new Product(12, "T-Shirt", 10.00, "Clothing"));
        products.add(new Product(13, "Jeans", 25.00, "Clothing"));
        products.add(new Product(14, "Sneakers", 40.00, "Clothing"));

        // Books
        products.add(new Product(15, "Java Programming Book", 22.00, "Books"));
        products.add(new Product(16, "Notebook (Pack of 3)", 5.00, "Books"));
    }
    public static List<String> getCategories() {
        List<String> categories = new ArrayList<>();
        for (Product p : products) {
            if (!categories.contains(p.category)) {
                categories.add(p.category);
            }
        }
        return categories;
    }
    public static List<Product> getProductsByCategory(String category) {
        List<Product> result = new ArrayList<>();
        for (Product p : products) {
            if (p.category.equalsIgnoreCase(category)) {
                result.add(p);
            }
        }
        return result;
    }
    public static Product getProductById(int id) {
        for (Product p : products) {
            if (p.id == id) {
                return p;
            }
        }
        return null;
    }
    public static void printFullCatalog() {
        for (String category : getCategories()) {
            System.out.println("-- " + category + " --");
            for (Product p : getProductsByCategory(category)) {
                System.out.println("   " + p);
            }
        }
    }
}
