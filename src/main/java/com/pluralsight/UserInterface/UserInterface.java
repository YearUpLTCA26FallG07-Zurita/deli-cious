package com.pluralsight.UserInterface;

import com.pluralsight.DeliDataManager.Ingredients;
import com.pluralsight.StoreProduct.Order;

public class UserInterface {
    private boolean running = true;
    private Order CustomerOrder = new Order();
    private Ingredients inventory = new Ingredients();

    public UserInterface() {
    }

    private void init() {
        //todo filewriter and bonus filereader go here

    }

    public void display() {
        init();
        TextColors.BORDER("""
                    Welcome to DELI
                    
                    Select an option to get started!
                    
                    1) Place New Order
                    2) View Favorites Menu
                    3) Lookup A Receipt
                    
                    0) Exit Application
                    """); //todo Replace with TITLE

        while (running) {
            int command = TextColors.ENTER_YOUR_COMMAND();

            switch (command) {
                case 1 -> processNewOrder();
                case 2 -> processFavoritesMenu();
                case 3 -> processReceiptLookup();
                case 0 -> {
                    return;
                }
                default -> TextColors.ERROR("INVALID ENTRY: Please enter selections from menu only."); //todo update with COMMAND_ERROR}
            }
        }
    }

    private void processNewOrder() {

        TextColors.BORDER("Selection: 1) Place New Order\n");
        System.out.println("""
                What would you like to order today?
                
                1) Sandwich
                2) Chips
                3) Drinks
                
                4) View Signature Combos
                
                0) Return to Main Menu
                """);
        int command = Console.ENTER_YOUR_COMMAND();
        //TextColors.BORDER();

        switch (command) {
            case 1 -> {
                //todo BONUS: add warning asking if user has allergies. Then only show safe ingredients.

                while (running) {
                    System.out.println("""
                            What size of bread would you like?
                            
                            1) Small   (4")
                            2) Medium  (8")
                            3) Large   (12")
                            """);

                    int sandwichSize = Console.ENTER_YOUR_COMMAND();

                    System.out.println("Select the type of bread you want:");
                    System.out.println("-------------------------------------");
                    for (int i = 0; i < inventory.getBreads().size(); i++){                                             // Program iterates through list in the event
                        System.out.printf("%d) ", i + 1);
                        System.out.println(inventory.getBreads().get(i));                                               // that new ingredients are added/removed.
                    }
                    System.out.println("-------------------------------------");
                    String bread = Console.promptForString("Enter your selection:");
                }
            }
        }
        
    }

    private void processFavoritesMenu() {
        
    }

    private void processReceiptLookup() {
        
    }
}
