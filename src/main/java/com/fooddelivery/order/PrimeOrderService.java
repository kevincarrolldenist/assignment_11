package com.fooddelivery.order;

import org.springframework.stereotype.Component;

@Component("primeOrderService")
public class PrimeOrderService implements OrderService {
    @Override
    public void placeOrder(String item, double amount) {
        System.out.println("Processing fast-tracked prime order for " + item + " with amount $" + amount);
    }
}
