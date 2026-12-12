package com.solidPrinciples.l;

public class UPIPayment implements PaymentService {
    @Override
    public void processRefund() {
        System.out.println("Processing UPI payment refund...");
    }

    @Override
    public void processPayment() {
        System.out.println("Processing UPI payment...");
    }
}
