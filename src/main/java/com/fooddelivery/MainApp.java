package com.fooddelivery;

import com.fooddelivery.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        String appName = context.getBean("applicationName", String.class);
        System.out.println("Application Name: " + appName);

        FoodDeliveryService foodDeliveryService = context.getBean(FoodDeliveryService.class);
        foodDeliveryService.processFoodOrder("Pizza", 25.50);
        System.out.println("\n--- Demonstrating direct bean retrieval and different configurations ---");
        System.out.println("Retrieving primeOrderService and UPIPaymentProcessor directly from context:");
        foodDeliveryService = new FoodDeliveryService(context.getBean("primeOrderService", com.fooddelivery.order.OrderService.class));
        foodDeliveryService.setNotificationService(context.getBean("smsNotificationService", com.fooddelivery.notification.NotificationService.class));
        foodDeliveryService.paymentProcessor = context.getBean("upiPaymentProcessor", com.fooddelivery.payment.PaymentProcessor.class); // Directly setting for demonstration
        foodDeliveryService.processPrimeFoodOrder("Sushi", 40.00);

        ((AnnotationConfigApplicationContext) context).close();
    }
}
