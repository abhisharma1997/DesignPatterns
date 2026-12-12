package com.solidPrinciples.o;

public class CreditPayment implements ProcessPayment {
    @Override
    public void processPayment(String orderId) {
        System.out.println("Processing credit card payment for order ID: " + orderId);
    }
}
