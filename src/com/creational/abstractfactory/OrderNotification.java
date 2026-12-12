package com.creational.abstractfactory;

public class OrderNotification {

    public void sendNotification(String message) {
        NotificationFactory factory = new EmailFactory();
       NotificationService notificationService = factory.createNotification();
       notificationService.sendNotification(message);
    }
}
