package com.example;

import static org.junit.Assert.*;
import org.junit.Test;

public class ProductTest {
    
    private final int validId = 1;
    private final String validName = "Laptop";
    private final double validPrice = 999.99;
    private final String validDescription = "High-performance laptop";
    private final int validQuantity = 5;
    
    @Test
    public void testProductInitializationWithFourArgs() {
        Product product = new Product(validId, validName, validPrice);
        
        assertNotNull("Product should be initialized", product);
        assertEquals("ID should match", validId, product.getId());
        assertEquals("Name should match", validName, product.getName());
        assertEquals("Price should match", validPrice, product.getPrice(), 0.001);
        assertEquals("Description should be empty", "", product.getDescription());
        assertEquals("Quantity should be 0", 0, product.getQuantity());
    }
    
    @Test
    public void testProductInitializationWithFiveArgs() {
        Product product = new Product(validId, validName, validPrice, validDescription, validQuantity);
        
        assertNotNull("Product should be initialized", product);
        assertEquals("ID should match", validId, product.getId());
        assertEquals("Name should match", validName, product.getName());
        assertEquals("Price should match", validPrice, product.getPrice(), 0.001);
        assertEquals("Description should match", validDescription, product.getDescription());
        assertEquals("Quantity should match", validQuantity, product.getQuantity());
    }
    
    @Test
    public void testGetId() {
        Product product = new Product(validId, validName, validPrice);
        assertEquals("ID should match", validId, product.getId());
    }
    
    @Test
    public void testSetId() {
        Product product = new Product(validId, validName, validPrice);
        product.setId(2);
        
        assertEquals("ID should be updated", 2, product.getId());
    }
    
    @Test
    public void testGetName() {
        Product product = new Product(validId, validName, validPrice);
        assertEquals("Name should match", validName, product.getName());
    }
    
    @Test
    public void testSetName() {
        Product product = new Product(validId, validName, validPrice);
        product.setName("Smartphone");
        
        assertEquals("Name should be updated", "Smartphone", product.getName());
    }
    
    @Test
    public void testGetPrice() {
        Product product = new Product(validId, validName, validPrice);
        assertEquals("Price should match", validPrice, product.getPrice(), 0.001);
    }
    
    @Test
    public void testSetPrice() {
        Product product = new Product(validId, validName, validPrice);
        product.setPrice(1299.99);
        
        assertEquals("Price should be updated", 1299.99, product.getPrice(), 0.001);
    }
    
    @Test
    public void testGetDescription() {
        Product product = new Product(validId, validName, validPrice, validDescription, validQuantity);
        assertEquals("Description should match", validDescription, product.getDescription());
    }
    
    @Test
    public void testSetDescription() {
        Product product = new Product(validId, validName, validPrice);
        product.setDescription("New description");
        
        assertEquals("Description should be updated", "New description", product.getDescription());
    }
    
    @Test
    public void testGetQuantity() {
        Product product = new Product(validId, validName, validPrice, validDescription, validQuantity);
        assertEquals("Quantity should match", validQuantity, product.getQuantity());
    }
    
    @Test
    public void testSetQuantity() {
        Product product = new Product(validId, validName, validPrice);
        product.setQuantity(10);
        
        assertEquals("Quantity should be updated", 10, product.getQuantity());
    }
    
    @Test
    public void testToString() {
        Product product = new Product(validId, validName, validPrice, validDescription, validQuantity);
        String str = product.toString();
        
        assertNotNull("toString should not return null", str);
        assertTrue("toString should contain id", str.contains("id=" + validId));
        assertTrue("toString should contain name", str.contains("name='" + validName + "'"));
        assertTrue("toString should contain price", str.contains("price=" + validPrice));
        assertTrue("toString should contain description", str.contains("description='" + validDescription + "'"));
        assertTrue("toString should contain quantity", str.contains("quantity=" + validQuantity));
    }
    
    @Test
    public void testToStringWithDefaultDescription() {
        Product product = new Product(validId, validName, validPrice);
        String str = product.toString();
        
        assertNotNull("toString should not return null", str);
        assertTrue("toString should contain id", str.contains("id=" + validId));
        assertTrue("toString should contain name", str.contains("name='" + validName + "'"));
    }
    
    @Test
    public void testProductEquality() {
        Product product1 = new Product(validId, validName, validPrice, validDescription, validQuantity);
        Product product2 = new Product(validId, validName, validPrice, validDescription, validQuantity);
        
        // Note: This test checks if they have the same values, not if they are the same object
        assertEquals("ID should be equal", product1.getId(), product2.getId());
        assertEquals("Name should be equal", product1.getName(), product2.getName());
        assertEquals("Price should be equal", product1.getPrice(), product2.getPrice(), 0.001);
        assertEquals("Description should be equal", product1.getDescription(), product2.getDescription());
        assertEquals("Quantity should be equal", product1.getQuantity(), product2.getQuantity());
    }
}

