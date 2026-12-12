package com.solidPrinciples.l;

public class Crypto implements NonRefundPayementService {
    @Override
    public void processPayment() {
        System.out.println("Processing crypto payment...");
    }
}
