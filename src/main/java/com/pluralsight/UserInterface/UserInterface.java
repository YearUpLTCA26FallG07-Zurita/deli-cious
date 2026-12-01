package com.pluralsight.UserInterface;

import com.pluralsight.DeliDataManager.Ingredients;
import com.pluralsight.StoreProduct.Chips;
import com.pluralsight.StoreProduct.Drink;
import com.pluralsight.StoreProduct.Sandwich;
import org.w3c.dom.Text;

import java.math.BigDecimal;

public class UserInterface {
    private boolean running = true;
    private Ingredients inventory = new Ingredients();
    private Sandwich sandwich = new Sandwich();
    private Chips chips = new Chips();
    private Drink drink = new Drink();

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
                default -> TextColors.ERROR("ERROR: Please enter selections from menu only.");
            }
        }
    }

    private void menuNewOrder() {
        TextColors.PAGE_HEADER("Place New Order");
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
                default -> TextColors.ERROR("ERROR: Please enter selections from menu only.");
            }
        }

    }

    private void processOrderNewSandwich() {
        //todo BONUS: add warning asking if user has allergies. Then only show safe ingredients.
        TextColors.PAGE_HEADER("Build A New Sandwich");

        int option;
        while (running) {
            TextColors.INSTRUCT("What size of bread would you like?");
            TextColors.MENU_LISTING("""
                    1) Small   (4")
                    2) Medium  (8")
                    3) Large   (12")""");

            option = TextColors.ENTER_YOUR_COMMAND();
            int breadSize;
            switch (option) {
                case 1 -> breadSize = 4;
                case 2 -> breadSize = 8;
                case 3 -> breadSize = 12;
                default -> TextColors.ERROR("ERROR: Please enter size selections from menu only.");
            }

            TextColors.INSTRUCT("\nSelect the type of bread you want:");

            //Checks size first to update calorie and price listing.
            for (int i = 0; i < inventory.getBreads().size(); i++) {
                switch (option) {
                    case 1 -> inventory.getBreads().get(i).setPrice(BigDecimal.valueOf(5.50));
                    case 2 -> {
                        inventory.getBreads().get(i).setPrice(BigDecimal.valueOf(7.00));
                        inventory.getBreads().get(i).setCalories(
                                inventory.getBreads().get(i).getCalories() * 2);
                    }
                    case 3 -> {
                        inventory.getBreads().get(i).setPrice(BigDecimal.valueOf(8.50));
                        inventory.getBreads().get(i).setCalories(
                                inventory.getBreads().get(i).getCalories() * 3);
                    }
                }
                //Then, loads in menu listings.
                TextColors.MENU_LISTING(inventory.getBreads().get(i));

            }
            option = TextColors.ENTER_YOUR_COMMAND();
            String breadType;

            boolean validSelection = false;
            while (!validSelection) {
                try {
                    for (int i = 0; i < inventory.getBreads().size(); i++) {
                        if (option == inventory.getBreads().get(i).getId()) {
                            breadType = inventory.getBreads().get(i).getName();
                            validSelection = true;
                            break;
                        }
                    }

                    if (!validSelection) {
                        throw new IllegalArgumentException(
                                TextColors.ERROR("ERROR: Please enter bread selections from menu only.")
                        );
                    }

                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
                option = TextColors.ENTER_YOUR_COMMAND();
            }

            TextColors.INSTRUCT("");
        }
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
