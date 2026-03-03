package com.example;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private List<Product> items;
    private double totalAmount;

    // Constructor
    public Cart() {
        this.items = new ArrayList<>();
        this.totalAmount = 0.0;
    }

    // Add product to cart
    public void addProduct(Product product) {
        items.add(product);
        calculateTotal();
        System.out.println("Added to cart: " + product.getName());
    }

    // Remove product from cart
    public boolean removeProduct(Product product) {
        boolean removed = items.remove(product);
        if (removed) {
            calculateTotal();
            System.out.println("Removed from cart: " + product.getName());
        } else {
            System.out.println("Product not found in cart: " + product.getName());
        }
        return removed;
    }

    // Calculate total amount
    public void calculateTotal() {
        totalAmount = 0.0;
        for (Product product : items) {
            totalAmount += product.getPrice() * product.getQuantity();
        }
    }

    // Clear cart
    public void clearCart() {
        items.clear();
        totalAmount = 0.0;
        System.out.println("Cart has been cleared.");
    }

    // Get cart items
    public List<Product> getItems() {
        return items;
    }

    // Get total amount
    public double getTotalAmount() {
        return totalAmount;
    }

    // Display cart contents
    public void displayCart() {
        System.out.println("\n===== Shopping Cart =====");
        if (items.isEmpty()) {
            System.out.println("Cart is empty.");
        } else {
            for (Product product : items) {
                System.out.println(product);
            }
            System.out.println("Total Amount: $" + totalAmount);
        }
        System.out.println("=========================\n");
    }
}
