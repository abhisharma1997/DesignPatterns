package com.solidPrinciples.l;

public interface PaymentService extends NonRefundPayementService {
    void processRefund();
}
