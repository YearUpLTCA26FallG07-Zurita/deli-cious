package com.pluralsight;

public class UserInterface {

    public UserInterface() {
    }

    private void init() {
        //todo filewriter and bonus filereader go here
        System.out.println("[init loaded]");
    }

    public void display() {
        init();

        System.out.println("Welcome to DELI");
    }
}
