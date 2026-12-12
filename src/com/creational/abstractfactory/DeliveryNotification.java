package com.creational.abstractfactory;

public class DeliveryNotification {

    public void sendNotification(String message) {
        NotificationFactory factory = new SmsFactory();
       NotificationService notificationService = factory.createNotification();
       notificationService.sendNotification(message);
    }
}
