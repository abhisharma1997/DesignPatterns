package com.solidPrinciples.s;

// This is bad example of Single Responsibility Principle, as it violates it by having
// multiple responsibilities in single class as to process order, send email and process
// payment
public class OrderServiceBad {
    public void processOrder(String orderId){
        System.out.println("Processing order with ID:"+orderId);

    }

    public void sendEmail(String email){
        System.out.println("Sending email to:"+email);
    }

    public void processPayment(String orderId){
        System.out.println("Processing payment for order ID:"+orderId);
    }

}
