package com.solidPrinciples.i;

public class Coder implements DevService {

    @Override
    public void develop() {
        System.out.println("Developing code...");
    }

    @Override
    public void test() {
        System.out.println("Testing code...");
    }
}
