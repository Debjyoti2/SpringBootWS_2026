package com.spring.SpringBootApp.design_patterns.adapter_dp;

public interface ProcessPayment {

    public PaymentResponse doPayment(PaymentRequest paymentRequest);
}
