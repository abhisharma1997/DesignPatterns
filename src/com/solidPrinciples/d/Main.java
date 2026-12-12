package com.solidPrinciples.d;

// Dependency Inversion principle states that high-level modules should not depend on
// low-level modules. Both should depend on abstractions. Abstractions should not depend on
// details. Details should depend on abstractions.
public class Main {
    public static void main(String[] args) {

        UserService userService = new UserService(new MongoDBService());
        userService.saveUser();
        userService.loadUser();

        UserService userService2 = new UserService(new MySqlService());
        userService2.saveUser();
        userService2.loadUser();


    }
}
