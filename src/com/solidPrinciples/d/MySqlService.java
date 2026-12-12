package com.solidPrinciples.d;

public class MySqlService implements PersistService {
    @Override
    public void save() {
        System.out.println("Saving data to MySQL");
    }

    @Override
    public void load() {
        System.out.println("Loading data from MySQL");
    }
}
