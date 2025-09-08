package com.fooddelivery.order;

import com.fooddelivery.notification.NotificationService;
import com.fooddelivery.payment.PaymentProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("normalOrderService")
public class NormalOrderService implements OrderService {
    private NotificationService notificationService;
    private PaymentProcessor paymentProcessor;
    @Autowired
    public NormalOrderService(@Qualifier("emailNotificationService") NotificationService notificationService , @Qualifier("cardPaymentProcessor")PaymentProcessor paymentProcessor) {
        this.notificationService = notificationService;
        this.paymentProcessor = paymentProcessor;
    }
    @Override
    public void placeOrder(String item, double amount) {
        System.out.println("Processing normal order for " + item + " with amount $" + amount);

    }

}
