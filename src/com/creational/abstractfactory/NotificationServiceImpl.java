package com.creational.abstractfactory;

public class NotificationServiceImpl implements NotificationService {
    @Override
    public void sendNotification(String message) {
        NotificationFactory notificationFactory = new EmailFactory();

        NotificationService notificationService = notificationFactory.createNotification();
        notificationService.sendNotification(message);

    }
}
