package com.dev_madan.store;

import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private PaymentService paymentService;

    public OrderService(PaymentService paymentService){
        this.paymentService = paymentService; // paymentService is a passed Object which is being stored in
        // class variable(paymentService)
        // OrderService.paymentService holds GPayService object
    }
    public void placeOrder(){
        paymentService.processPayment(7700);
        // here paymentService is a ref to object of GPayService so it can access processPayment()
    }
}
