package com.solidPrinciples.o;

// This class violates Open/Closed Principle as it is not open for extension and closed
// for modification. As if we want to add new payment type, we need to modify this class
// and test it again
public class ProcessPaymentBad {

    public void processPayment(String orderId,String type){
        if(type.equals("UPI")){
            System.out.println("Processing UPI payment for order ID:"+orderId);
        } else if (type.equals("CARD")){
            System.out.println("Processing CARD payment for order ID:"+orderId);
        }
    }
}
