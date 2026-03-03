package com.example;

public class App 
{
    public static void main( String[] args )
    {
        System.out.println("===== Ecommerce Application =====\n");
        System.out.println("--- Login Demo ---");
        Login login = new Login("admin", "password123");
        login.login("admin", "wrongpassword");
        login.login("admin", "password123");
        System.out.println("Is logged in: " + login.isLoggedIn());
        login.logout();
        System.out.println("Is logged in after logout: " + login.isLoggedIn());
        System.out.println("\n--- Product Demo ---");
        Product product1 = new Product(1, "Laptop", 999.99, "High-performance laptop", 1);
        Product product2 = new Product(2, "Smartphone", 599.99, "Latest smartphone model", 2);
        Product product3 = new Product(3, "Headphones", 149.99, "Wireless noise-canceling headphones", 1);

        System.out.println(product1);
        System.out.println(product2);
        System.out.println(product3);

        System.out.println("\n--- Cart Demo ---");
        Cart cart = new Cart();

        cart.addProduct(product1);
        cart.addProduct(product2);
        cart.addProduct(product3);

        cart.displayCart();
   
        cart.removeProduct(product2);
        
        cart.displayCart();
 
        System.out.println("--- Payment Demo ---");
        Payment payment = new Payment(cart.getTotalAmount(), "Credit Card");
        System.out.println(payment.getPaymentDetails());
        

        boolean paymentSuccess = payment.processPayment();
        System.out.println("Payment processed: " + paymentSuccess);
        System.out.println(payment.getPaymentDetails());
     
        System.out.println("\n--- Payment Failed Demo ---");
        Payment failedPayment = new Payment(-50.0, "Debit Card");
        failedPayment.processPayment();
        System.out.println(failedPayment.getPaymentDetails());

        System.out.println("\n===== Complete Ecommerce Flow =====");
        
        login.login("admin", "password123");
        
        Cart newCart = new Cart();
        
        Product laptop = new Product(101, "Gaming Laptop", 1499.99, "Powerful gaming laptop", 1);
        Product mouse = new Product(102, "Wireless Mouse", 29.99, "Ergonomic wireless mouse", 2);
        Product keyboard = new Product(103, "Mechanical Keyboard", 89.99, "RGB mechanical keyboard", 1);
        
        newCart.addProduct(laptop);
        newCart.addProduct(mouse);
        newCart.addProduct(keyboard);
        
        newCart.displayCart();

        Payment finalPayment = new Payment(newCart.getTotalAmount(), "PayPal");
        System.out.println("Processing payment...");
        finalPayment.processPayment();
        
        if (finalPayment.getStatus().equals("SUCCESS")) {
            System.out.println("Order placed successfully!");
            newCart.clearCart();
        }
        
        login.logout();
        
        System.out.println("\n===== Demo Complete =====");
    }
}

