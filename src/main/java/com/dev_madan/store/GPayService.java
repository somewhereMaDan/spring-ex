package com.dev_madan.store;

import org.springframework.stereotype.Service;

@Service
public class GPayService implements PaymentService {
    @Override
    public void processPayment(double amount){
        System.out.println("G-PAY amount: " + amount);
    }
}
