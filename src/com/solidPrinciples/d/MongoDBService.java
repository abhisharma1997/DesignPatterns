package com.solidPrinciples.d;

public class MongoDBService implements PersistService {
    @Override
    public void save() {
        System.out.println("Saving data to MongoDB");
    }

    @Override
    public void load() {
        System.out.println("Loading data from MongoDB");
    }
}
