package com.example;

import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.Before;
import java.util.List;

public class CartTest {
    
    private Cart cart;
    private Product product1;
    private Product product2;
    
    @Before
    public void setUp() {
        cart = new Cart();
        product1 = new Product(1, "Laptop", 999.99, "High-performance laptop", 1);
        product2 = new Product(2, "Smartphone", 599.99, "Latest smartphone", 2);
    }
    
    @Test
    public void testCartInitialization() {
        assertNotNull("Cart should be initialized", cart);
        assertTrue("Cart should be empty initially", cart.getItems().isEmpty());
        assertEquals("Total amount should be 0", 0.0, cart.getTotalAmount(), 0.001);
    }
    
    @Test
    public void testAddProduct() {
        cart.addProduct(product1);
        
        assertEquals("Cart should have 1 item", 1, cart.getItems().size());
        assertEquals("Total should be 999.99", 999.99, cart.getTotalAmount(), 0.001);
    }
    
    @Test
    public void testAddMultipleProducts() {
        cart.addProduct(product1);
        cart.addProduct(product2);
        
        assertEquals("Cart should have 2 items", 2, cart.getItems().size());
        // Total = (999.99 * 1) + (599.99 * 2) = 999.99 + 1199.98 = 2199.97
        assertEquals("Total should be 2199.97", 2199.97, cart.getTotalAmount(), 0.001);
    }
    
    @Test
    public void testRemoveProduct() {
        cart.addProduct(product1);
        cart.addProduct(product2);
        
        boolean removed = cart.removeProduct(product1);
        
        assertTrue("Product should be removed", removed);
        assertEquals("Cart should have 1 item", 1, cart.getItems().size());
    }
    
    @Test
    public void testRemoveNonExistentProduct() {
        cart.addProduct(product1);
        
        Product nonExistent = new Product(99, "NonExistent", 100.0);
        boolean removed = cart.removeProduct(nonExistent);
        
        assertFalse("Removing non-existent product should return false", removed);
        assertEquals("Cart should still have 1 item", 1, cart.getItems().size());
    }
    
    @Test
    public void testCalculateTotal() {
        cart.addProduct(product1);
        cart.addProduct(product2);
        
        cart.calculateTotal();
        
        assertEquals("Total should be calculated correctly", 2199.97, cart.getTotalAmount(), 0.001);
    }
    
    @Test
    public void testClearCart() {
        cart.addProduct(product1);
        cart.addProduct(product2);
        
        cart.clearCart();
        
        assertTrue("Cart should be empty after clear", cart.getItems().isEmpty());
        assertEquals("Total should be 0 after clear", 0.0, cart.getTotalAmount(), 0.001);
    }
    
    @Test
    public void testGetItems() {
        cart.addProduct(product1);
        cart.addProduct(product2);
        
        List<Product> items = cart.getItems();
        
        assertNotNull("Items list should not be null", items);
        assertEquals("Items list size should match", 2, items.size());
        assertTrue("Items should contain product1", items.contains(product1));
        assertTrue("Items should contain product2", items.contains(product2));
    }
    
    @Test
    public void testGetTotalAmount() {
        assertEquals("Initial total should be 0", 0.0, cart.getTotalAmount(), 0.001);
        
        cart.addProduct(product1);
        assertEquals("Total should be 999.99", 999.99, cart.getTotalAmount(), 0.001);
        
        cart.addProduct(product2);
        assertEquals("Total should be 2199.97", 2199.97, cart.getTotalAmount(), 0.001);
    }
}

