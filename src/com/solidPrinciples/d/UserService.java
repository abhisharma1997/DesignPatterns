package com.solidPrinciples.d;

public class UserService {

    private PersistService persistService;

    public UserService(PersistService persistService) {
        this.persistService = persistService;
    }

    public void saveUser() {
        persistService.save();
    }

    public void loadUser() {
        persistService.load();
    }
}
