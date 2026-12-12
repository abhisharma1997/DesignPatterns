package com.creational.factory;

public class DeliveryNotification {

    public void sendNotification(String message) {
       NotificationService notificationService = NotificationFactory.createNotification("email");
       notificationService.sendNotification(message);
    }
}
