package com.fooddelivery;

import com.fooddelivery.order.OrderService;
import com.fooddelivery.payment.PaymentProcessor;
import com.fooddelivery.notification.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class FoodDeliveryService {

    private final OrderService orderService;

    @Autowired
    @Qualifier("cardPaymentProcessor")
    PaymentProcessor paymentProcessor;

    private NotificationService notificationService;

    public FoodDeliveryService(@Qualifier("normalOrderService") OrderService orderService) {
        this.orderService = orderService;
        System.out.println("FoodDeliveryService initialized with NormalOrderService (Constructor Injection)");
    }

    @Autowired
    @Qualifier("emailNotificationService")
    public void setNotificationService(NotificationService notificationService) {
        this.notificationService = notificationService;
        System.out.println("NotificationService set to EmailNotificationService (Setter Injection)");
    }

    public void processFoodOrder(String item, double amount) {
        System.out.println("\n--- Processing New Food Order ---");
        orderService.placeOrder(item, amount);
        paymentProcessor.processPayment(amount);
        notificationService.sendNotification("Your order for " + item + " has been placed and paid.");
        System.out.println("--- Order Processing Complete ---");
    }

    public void processPrimeFoodOrder(String item, double amount) {
        System.out.println("\n--- Processing New Prime Food Order ---");
        System.out.println("Attempting to process prime order, but FoodDeliveryService is configured with: " + orderService.getClass().getSimpleName());
        orderService.placeOrder(item, amount);
        paymentProcessor.processPayment(amount);
        notificationService.sendNotification("Your prime order for " + item + " has been placed and paid.");
        System.out.println("--- Prime Order Processing Complete ---");
    }
}
