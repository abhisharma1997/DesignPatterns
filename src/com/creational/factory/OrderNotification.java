package com.creational.factory;

public class OrderNotification {

    public void sendNotification(String message) {
       NotificationService notificationService = NotificationFactory.createNotification("sms");
       notificationService.sendNotification(message);
    }
}
