package com.pluralsight.UserInterface;

public class UserInterface {
    private boolean running = true;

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
        
    }

    private void processFavoritesMenu() {
        
    }

    private void processReceiptLookup() {
        
    }
}
