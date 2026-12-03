package com.pluralsight.UserInterface;

import com.pluralsight.DeliDataManager.Ingredients;
import com.pluralsight.DeliDataManager.ReceiptPrinter;
import com.pluralsight.StoreProduct.Chips;
import com.pluralsight.StoreProduct.Drink;
import com.pluralsight.StoreProduct.Product;
import com.pluralsight.StoreProduct.Sandwich;
import org.w3c.dom.Text;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class UserInterface {
    public static ArrayList<Ingredients> SandwichBuild = new ArrayList<>();
    private boolean running = true;
    private final Ingredients inventory = new Ingredients();
    private final Sandwich deli = new Sandwich();
    private final Chips chips = new Chips();
    private final Drink drink = new Drink();

    public UserInterface() {
    }

    private void init() {
        testOrder();
        //todo filewriter and bonus filereader go here

    }

    public void testOrder(){
        Sandwich test = new Sandwich(
                4,
                "Test Sandwich",
                BigDecimal.valueOf(15.00),
                12,
                Ingredients.WHITE_BREAD,
                Ingredients.HAM,
                Ingredients.BACON,
                Ingredients.CHEDDAR,
                Ingredients.PROVOLONE,
                Ingredients.LETTUCE,
                Ingredients.TOMATOES,
                Ingredients.PICKLES,
                Ingredients.MAYO,
                Ingredients.ITALIAN,
                false);

        Product.ShoppingCart.add(test);
        ReceiptPrinter.saveReceipt(Product.ShoppingCart);
    }

    static int option;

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
            int command = inputValidityChecker(0, 3, "Please enter menu numbers only.");

            switch (command) {
                case 1 -> menuNewOrder();
                case 2 -> processFavoritesMenu();
                case 3 -> processReceiptLookup();
                case 0 -> {
                    return;
                }
                default -> {
                }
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

        int command = inputValidityChecker(0, 4, "Please enter selections from menu only.");

        while (running) {
            switch (command) {
                case 1 -> processSetBreadSizeTypeRequest();
                case 2 -> processOrderChips();
                case 3 -> processOrderDrink();
                case 4 -> processSignatureMenu();
                case 0 -> {
                    return;
                }
                default -> {
                }
            }
        }
    }

    private void processSetBreadSizeTypeRequest() { //Step 1: Choose Bread Size ]--------------------------------------------------------------------------------------------------------------------
        //todo BONUS: add warning asking if user has allergies. Then only show safe ingredients.
        TextColors.PAGE_HEADER("Build A New Sandwich");
        int breadSize;

        while (running) {
            TextColors.INSTRUCT("What size of bread would you like?");
            TextColors.MENU_LISTING("""
                    1) Small   (4")
                    2) Medium  (8")
                    3) Large   (12")
                    
                    0) Cancel order""");

            option = inputValidityChecker(0, 3, "Please enter size selections from menu only.");

            switch (option) {
                case 1, 2, 3 -> breadSize = deli.updateBreadSize(option);
                case 0 -> {return;}
            }
            Ingredients breadType;
            //Adjusts pricing based on selected bread size
            inventory.increasePriceBySize(option);

            TextColors.INSTRUCT("Select the type of bread you want:");

            //loads menu
            displayIngredients(inventory.getBreads());

            breadType = inputValidityChecker(inventory.getBreads(), "Please enter bread selections from menu only.");
            SandwichBuild.add(breadType);
        }
    }
    public void processSetMeatToppingsRequest() {//Step 3: Choose Meat Toppings]--------------------------------------------------------------------------------------------------------------------
        Ingredients meatOption1;
        Ingredients meatOption2;

        //Label that updates with input and previews sandwich order in header.
        String orderPreview;
//        if (breadType.getId() == 4) {
//            orderPreview = "%d\" %s".formatted(breadSize, breadType.getName());
//        } else {
//            orderPreview = "%d\" %s Sandwich".formatted(breadSize, breadType.getName());
//        }

        while (running) {
//            TextColors.PAGE_HEADER(orderPreview + ": Select Meat Toppings");
            TextColors.INSTRUCT("Select a meat topping:");

            //Shows meat menu for first selection
            displayIngredients(inventory.getMeats());

            meatOption1 = inputValidityChecker(inventory.getMeats(), "Please enter meat selections from menu only.");

            //Confirms selection and offers to add extra meat topping on sandwich.
            TextColors.CONFIRM("You selected %s".formatted(meatOption1.getName()));
            TextColors.INSTRUCT("Would you like to add extra %s to your sandwich? (+$%.2f)".formatted(meatOption1.getName(), meatOption1.getPriceExtra()));
            TextColors.MENU_LISTING("""
                    1) Yes
                    2) Add another meat topping
                    3) Change meat topping
                    4) Go to cheese toppings
                    
                    0) Cancel order""");

            option = inputValidityChecker(0, 4, "Please enter options from menu only.");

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

    private int inputValidityChecker(int minSelection, int maxSelection, String errorMessage) {
        while (true) {
            try {
                int option = TextColors.ENTER_YOUR_COMMAND();

                if (option < minSelection || option > maxSelection) {
                    throw new IllegalArgumentException(
                            TextColors.ERROR("ERROR: " + errorMessage));
                }
                return option;

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public Ingredients inputValidityChecker(ArrayList<Ingredients> list, String errorMessage) {
        while (true) {
            int option = TextColors.ENTER_YOUR_COMMAND();

            for (Ingredients ingredient : list) {
                if (option == ingredient.getId()) {
                    return ingredient;
                }
            }
            System.out.println(errorMessage);
        }
    }

    public void displayIngredients(ArrayList<Ingredients> list) {
        for (Ingredients ingredients : list) {
            TextColors.MENU_LISTING(ingredients);
        }
        TextColors.MENU_LISTING(TextColors.BOLD + TextColors.UNDERLINE + "\n0) Cancel order");
    }
}
