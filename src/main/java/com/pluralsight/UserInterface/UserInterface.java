package com.pluralsight.UserInterface;

import com.pluralsight.StoreProduct.Order;

public class UserInterface {
    private boolean running = true;
    private Order CustomerOrder;

    public UserInterface() {
    }

    private void init() {
        //todo filewriter and bonus filereader go here
        System.out.println("[init loaded]");
    }

    public void display() {
        while (running) {
            init();
            //todo COLOR: update with TITLE

            System.out.println("Welcome to DELI");

            System.out.println("""
                    Select an option to get started!
                    
                    1) Place New Order
                    2) View Favorites Menu
                    3) Lookup A Receipt
                    
                    0) Exit Application""");

            int command = Console.promptForInt("Enter your command: "); //todo update with COMMAND

            switch (command) {
                case 1 -> processNewOrder();
                case 2 -> processFavoritesMenu();
                case 3 -> processReceiptLookup();
                case 0 -> {
                    return;
                }
                default -> System.out.println("Enter valid input"); //todo update with COMMAND_ERROR}
            }
        }
    }

    private void processNewOrder() {

        System.out.println("""
                What would you like to order today?
                
                1) Sandwich
                2) Chips
                3) Drinks
                
                4) View Signature Combos
                
                0) Return to Main Menu""");

        int command = Console.promptForInt("Enter your command"); //todo update with COMMAND

        switch (command) {
            case 1 -> {
                while (running) {
                    System.out.println("""
                            Select the type of bread you want:""");
                }
            }
        }
        
    }

    private void processFavoritesMenu() {
        
    }

    private void processReceiptLookup() {
        
    }
}
