package com.dev_madan.store;

public class PaytmService implements PaymentService{
    @Override
    public void processPayment(double amount) {
        System.out.println("Paytm amount: " + amount);
    }
}
