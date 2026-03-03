package com.example;

import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.Before;

public class PaymentTest {
    
    private Payment payment;
    private final double validAmount = 100.0;
    private final String validPaymentMethod = "Credit Card";
    
    @Before
    public void setUp() {
        payment = new Payment(validAmount, validPaymentMethod);
    }
    
    @Test
    public void testPaymentInitialization() {
        assertNotNull("Payment should be initialized", payment);
        assertEquals("Amount should match", validAmount, payment.getAmount(), 0.001);
        assertEquals("Payment method should match", validPaymentMethod, payment.getPaymentMethod());
        assertEquals("Status should be PENDING", "PENDING", payment.getStatus());
    }
    
    @Test
    public void testProcessPaymentWithValidAmount() {
        boolean result = payment.processPayment();
        
        assertTrue("Payment with valid amount should succeed", result);
        assertEquals("Status should be SUCCESS", "SUCCESS", payment.getStatus());
    }
    
    @Test
    public void testProcessPaymentWithZeroAmount() {
        Payment zeroPayment = new Payment(0.0, validPaymentMethod);
        
        boolean result = zeroPayment.processPayment();
        
        assertFalse("Payment with zero amount should fail", result);
        assertEquals("Status should be FAILED", "FAILED", zeroPayment.getStatus());
    }
    
    @Test
    public void testProcessPaymentWithNegativeAmount() {
        Payment negativePayment = new Payment(-50.0, validPaymentMethod);
        
        boolean result = negativePayment.processPayment();
        
        assertFalse("Payment with negative amount should fail", result);
        assertEquals("Status should be FAILED", "FAILED", negativePayment.getStatus());
    }
    
    @Test
    public void testGetPaymentDetails() {
        String details = payment.getPaymentDetails();
        
        assertNotNull("Payment details should not be null", details);
        assertTrue("Details should contain paymentId", details.contains("Payment ID:"));
        assertTrue("Details should contain amount", details.contains("Amount: $100.0"));
        assertTrue("Details should contain payment method", details.contains("Payment Method: Credit Card"));
        assertTrue("Details should contain status", details.contains("Status: PENDING"));
    }
    
    @Test
    public void testGetPaymentId() {
        String paymentId = payment.getPaymentId();
        
        assertNotNull("Payment ID should not be null", paymentId);
        assertFalse("Payment ID should not be empty", paymentId.isEmpty());
    }
    
    @Test
    public void testSetPaymentId() {
        String newPaymentId = "TEST-12345";
        payment.setPaymentId(newPaymentId);
        
        assertEquals("Payment ID should be updated", newPaymentId, payment.getPaymentId());
    }
    
    @Test
    public void testGetAmount() {
        assertEquals("Amount should match", validAmount, payment.getAmount(), 0.001);
    }
    
    @Test
    public void testSetAmount() {
        payment.setAmount(200.0);
        
        assertEquals("Amount should be updated", 200.0, payment.getAmount(), 0.001);
    }
    
    @Test
    public void testGetPaymentMethod() {
        assertEquals("Payment method should match", validPaymentMethod, payment.getPaymentMethod());
    }
    
    @Test
    public void testSetPaymentMethod() {
        payment.setPaymentMethod("Debit Card");
        
        assertEquals("Payment method should be updated", "Debit Card", payment.getPaymentMethod());
    }
    
    @Test
    public void testGetStatus() {
        assertEquals("Initial status should be PENDING", "PENDING", payment.getStatus());
    }
    
    @Test
    public void testSetStatus() {
        payment.setStatus("FAILED");
        
        assertEquals("Status should be updated", "FAILED", payment.getStatus());
    }
    
    @Test
    public void testPaymentDetailsAfterProcessing() {
        payment.processPayment();
        
        String details = payment.getPaymentDetails();
        assertTrue("Details should contain SUCCESS status", details.contains("Status: SUCCESS"));
    }
}

