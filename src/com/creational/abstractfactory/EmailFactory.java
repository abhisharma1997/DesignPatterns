package com.creational.abstractfactory;

public class EmailFactory implements NotificationFactory {
    @Override
    public NotificationService createNotification() {
        return new EmailNotification();
    }
}
