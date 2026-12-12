package com.solidPrinciples.l;

public class CardPayment implements PaymentService{
    @Override
    public void processRefund() {
        System.out.println("Processing card payment refund...");
    }

    @Override
    public void processPayment() {
        System.out.println("Processing card payment...");
    }
}
