package com.solidPrinciples.l;

// Now who ever implements this interface has to implement both methods even if they
// dont need to implement both, for example crypto doesnt need to implement refund method.
// So, this will violate Liskov Substituion Principle.
public interface PaymentServiceBad {
    void processPayment();
    void processRefund();
}
