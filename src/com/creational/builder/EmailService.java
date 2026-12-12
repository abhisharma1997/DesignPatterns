package com.creational.builder;

public class EmailService {

    public void sendEmail(){
        User user = new User.UserBuilder().setAge(10).setCity("Chandigarh").setEmail("abc@gmail.com").setName("ABC").build();

        System.out.println("User Email Sent:" +user);
    }

}
