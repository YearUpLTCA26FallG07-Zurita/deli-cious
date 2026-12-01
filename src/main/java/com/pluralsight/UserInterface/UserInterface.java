package com.pluralsight.UserInterface;

import com.pluralsight.DeliDataManager.Ingredients;
import com.pluralsight.StoreProduct.Chips;
import com.pluralsight.StoreProduct.Drink;
import com.pluralsight.StoreProduct.Sandwich;

public class UserInterface {
    private boolean running          = true;
    private Ingredients inventory    = new Ingredients();
    private Sandwich sandwich        = new Sandwich();
    private Chips chips              = new Chips();
    private Drink drink              = new Drink();

    public UserInterface() {
    }

    private void init() {
        //todo filewriter and bonus filereader go here

    }

    public void display() {
        init();
        System.out.println("Welcome to the DELI");      //todo Replace with TITLE
        TextColors.BORDER();
        TextColors.INSTRUCT("Select an option to get started!");
        TextColors.MENU_LISTING("""
                1) Place New Order
                2) View Favorites Menu
                3) Lookup A Receipt"""
                + "\u001B[38;2;186;32;58m" +
                "\n\n0) Exit Application");

        while (running) {
            int command = TextColors.ENTER_YOUR_COMMAND();

            switch (command) {
                case 1 -> menuNewOrder();
                case 2 -> processFavoritesMenu();
                case 3 -> processReceiptLookup();
                case 0 -> {
                    return;
                }
                default -> TextColors.ERROR("INVALID ENTRY: Please enter selections from menu only.");
            }
        }
    }

    private void menuNewOrder() {
        TextColors.PAGE_HEADER("Selection: 1) Place New Order");
        TextColors.INSTRUCT("What would you like to order today?");
        TextColors.MENU_LISTING("""
                1) Sandwich
                2) Chips
                3) Drinks"""
                + TextColors.BOLD + TextColors.UNDERLINE + "\u001B[38;2;229;87;139m" +      //todo Find a way to simplify this
                "\n\n4) View Signature Combos"
                + "\u001B[38;2;186;32;58m" +
                "\n\n0) Return to Main Menu" + TextColors.RESET);

        int command = TextColors.ENTER_YOUR_COMMAND();
        
        while (running) {
            switch (command) {
                case 1 -> processOrderNewSandwich();
                case 2 -> processOrderChips();
                case 3 -> processOrderDrink();
                case 4 -> processSignatureMenu();
                case 0 -> {
                    return;
                }
                default -> TextColors.ERROR("INVALID ENTRY: Please enter selections from menu only.");
            }
        }

//        switch (command) {
//            case 1 -> {
//                //todo BONUS: add warning asking if user has allergies. Then only show safe ingredients.
//
//                while (running) {
//                    System.out.println("""
//                            What size of bread would you like?
//                            
//                            1) Small   (4")
//                            2) Medium  (8")
//                            3) Large   (12")
//                            """);
//
//                    int sandwichSize = TextColors.ENTER_YOUR_COMMAND();
//
//                    System.out.println("Select the type of bread you want:");
//                    System.out.println("-------------------------------------");
//                    for (int i = 0; i < inventory.getBreads().size(); i++){                                             // Program iterates through list in the event
//                        System.out.printf("%d) ", i + 1);
//                        System.out.println(inventory.getBreads().get(i));                                               // that new ingredients are added/removed.
//                    }
//                    System.out.println("-------------------------------------");
//                    String bread = Console.promptForString("Enter your selection:");
//                }
//            }
//        }
        
    }

    private void processOrderNewSandwich() {
        
    }

    private void processOrderChips() {
        
    }

    private void processOrderDrink() {
        
    }

    private void processSignatureMenu() {
        
    }

    private void processFavoritesMenu() {
        
    }

    private void processReceiptLookup() {
        
    }
}
