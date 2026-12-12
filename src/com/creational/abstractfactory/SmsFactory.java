package com.creational.abstractfactory;

public class SmsFactory implements NotificationFactory {
    @Override
    public NotificationService createNotification() {
        return new SMSNotification();
    }
}
