package com.creational.factory;

public class NotificationServiceImpl implements NotificationService {
    @Override
    public void sendNotification(String message) {
        System.out.println("Sending notification: " + message);
    }
}
