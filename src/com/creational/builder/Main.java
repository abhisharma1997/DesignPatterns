package com.creational.builder;

public class Main {

    public static void main(String[] args){
        new EmailService().sendEmail();
        new MigrationService().migrate();
    }
}
