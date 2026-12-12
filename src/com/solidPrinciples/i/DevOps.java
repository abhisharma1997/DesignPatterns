package com.solidPrinciples.i;

public class DevOps implements DevOpsService {

   @Override
    public void deploy() {
        System.out.println("DevOps is deploying the application.");
    }
}
