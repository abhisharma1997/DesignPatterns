package com.solidPrinciples.l;

import java.util.List;

// Liskov Susbstitution Principle LSP states that object of superclass should be
// replaceable with object of subclass without affecting the functionality of program.
public class Main {
    public static void main(String[] args) {
//        PaymentService paymentService = new CardPayment();
//        paymentService.processPayment();
//        paymentService.processRefund();
//
//        PaymentService upiPayementService = new UPIPayment();
//        upiPayementService.processPayment();
//        upiPayementService.processRefund();

        List<PaymentService> paymentServices = List.of(new CardPayment(), new UPIPayment());
        for (PaymentService service : paymentServices) {
            service.processPayment();
            service.processRefund();
        }

        NonRefundPayementService nonRefundPayementService = new Crypto();
        nonRefundPayementService.processPayment();




    }
}
