package com.corejava.java8;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

class Product {
    private int id;
    private String name;
    private double price;

    // Constructor
    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void display() {
        System.out.println("Product ID: " + id + ", Name: " + name + ", Price: $" + price);
    }

    public static boolean isExpensive(Product product) {
        return product.getPrice() > 50.0; // Expensive products
    }
}

public class MethodReferenceRealTimeExample {
    public static void main(String[] args) {
        // List of Products
        List<Product> products = new ArrayList<>();
        products.add(new Product(1, "Laptop", 1200.0));
        products.add(new Product(2, "Mouse", 25.0));
        products.add(new Product(3, "Keyboard", 45.0));
        products.add(new Product(4, "Monitor", 300.0));

        // 1. **Instance Method Reference**: Display product details
        System.out.println("Product Details:");
        products.forEach(Product::display);

        // 2. **Static Method Reference**: Filter expensive products
        System.out.println("\nExpensive Products:");
        products.stream()
                .filter(Product::isExpensive)
                .forEach(Product::display);

        // 3. **Instance Method of an Arbitrary Object**: Sort products by name
        System.out.println("\nProducts Sorted by Name:");
        products.stream()
                .sorted(Comparator.comparing(Product::getName))
                .forEach(Product::display);

        // 4. **Constructor Reference**: Creating new objects dynamically (Optional Example)
        System.out.println("\nProduct Creation Using Constructor Reference:");
        List<String> productNames = List.of("Tablet", "Smartphone", "Smartwatch");
        List<Product> newProducts = createProducts(productNames, Product::new);
        newProducts.forEach(Product::display);
    }

    // Helper Method for Constructor Reference
    public static List<Product> createProducts(List<String> names, ProductCreator creator) {
        List<Product> products = new ArrayList<>();
        int id = 100; // Starting ID for new products
        for (String name : names) {
            products.add(creator.create(id++, name, 99.99)); // Default price for simplicity
        }
        return products;
    }

    @FunctionalInterface
    interface ProductCreator {
        Product create(int id, String name, double price);
    }
}


/*
Suppose you have this products list:
List<Product> products = new ArrayList<>();
products.add(new Product(1, "Laptop", 1200.0));
products.add(new Product(2, "Mouse", 25.0));
products.add(new Product(3, "Keyboard", 45.0));
products.add(new Product(4, "Monitor", 300.0));

When you call products.forEach(Product::display);, the display method of each Product object in the list is executed. It’s equivalent to the following:
using lambda expression:-
products.forEach(product -> product.display());

*/
