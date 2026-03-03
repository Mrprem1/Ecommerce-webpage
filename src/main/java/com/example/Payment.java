package com.example;

import java.util.UUID;

public class Payment {
    private String paymentId;
    private double amount;
    private String paymentMethod;
    private String status;

    // Constructor
    public Payment(double amount, String paymentMethod) {
        this.paymentId = UUID.randomUUID().toString();
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.status = "PENDING";
    }

    // Process payment
    public boolean processPayment() {
        if (amount <= 0) {
            this.status = "FAILED";
            return false;
        }
        this.status = "SUCCESS";
        return true;
    }

    // Get payment details
    public String getPaymentDetails() {
        return "Payment Details:\n" +
               "Payment ID: " + paymentId + "\n" +
               "Amount: $" + amount + "\n" +
               "Payment Method: " + paymentMethod + "\n" +
               "Status: " + status;
    }

    // Getters and Setters
    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
