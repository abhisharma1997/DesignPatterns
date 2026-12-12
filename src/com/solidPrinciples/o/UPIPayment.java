package com.solidPrinciples.o;

public class UPIPayment implements ProcessPayment {
    @Override
    public void processPayment(String orderId) {
        System.out.println("Processing UPI payment for order ID: " + orderId);
    }
}
