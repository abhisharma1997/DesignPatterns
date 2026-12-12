package com.creational.builder;

public class MigrationService {

    public void migrate(){
        User user = new User.UserBuilder().setAge(10).setCity("Chandigarh").setEmail("abc@gmail.com").setName("ABC").build();

        System.out.println("User Migrated:" +user);
    }


}
