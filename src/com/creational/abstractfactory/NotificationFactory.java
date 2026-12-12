package com.creational.abstractfactory;

import java.util.List;

public interface NotificationFactory {

    public NotificationService createNotification();


//    public static NotificationService createNotification(String type) {
//        if (type.equalsIgnoreCase("EMAIL")) {
//            return new EmailNotification();
//        } else if (type.equalsIgnoreCase("SMS")) {
//            return new SMSNotification();
//        }
//        throw new IllegalArgumentException("Unknown notification type: " + type);
//    }
//
//    public static List<NotificationService> createNotifications(List<String> types) {
//        return types.stream()
//                .map(NotificationFactory::createNotification)
//                .toList();
//    }
}
