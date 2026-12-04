package com.pluralsight.UserInterface;

import com.pluralsight.DeliDataManager.Ingredients;
import com.pluralsight.DeliDataManager.ReceiptPrinter;
import com.pluralsight.StoreProduct.Chips;
import com.pluralsight.StoreProduct.Drink;
import com.pluralsight.StoreProduct.Product;
import com.pluralsight.StoreProduct.Sandwich;
import jdk.swing.interop.SwingInterOpUtils;
import org.w3c.dom.Text;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class UserInterface {
    public static ArrayList<Ingredients> SandwichBuild = new ArrayList<>();
    private boolean running = true;
    private final Ingredients inventory = new Ingredients();
    private final Chips chips = new Chips();
    private final Sandwich deli = new Sandwich();
    private final Drink drink = new Drink();
    private final ReceiptPrinter printer = new ReceiptPrinter();

    public UserInterface() {
    }

    private void init() {
        testOrder();
        //todo filewriter and bonus filereader go here

    }

    public void testOrder() {
        Sandwich test = new Sandwich(
                1,
                "Test Sandwich",
                100,
                12.0,
                BigDecimal.valueOf(15.00),
                4,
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

        Chips.KETTLE_JALAPENO.setCartQuantity(1);
        Chips.LATE_JULY_NACHO_CHIPOTLE.setCartQuantity(1);
        Drink.SPRITE.setCartQuantity(1);
        Drink.FANTA_ORANGE.setCartQuantity(1);

        Product.ShoppingCart.add(test);
        Product.ShoppingCart.add(test);
        Product.ShoppingCart.add(Chips.KETTLE_JALAPENO);
        Product.ShoppingCart.add(Chips.LATE_JULY_NACHO_CHIPOTLE);
        Product.ShoppingCart.add(Drink.SPRITE);
        Product.ShoppingCart.add(Drink.FANTA_ORANGE);

        TextColors.CONFIRM("Order built.");
    }

    public void display() {
        System.out.println("Welcome to the DELI");      //todo Replace with TITLE
        init();

        while (running) {
            TextColors.PAGE_HEADER("Main Menu");
            TextColors.INSTRUCT("Select an option to get started!");
            TextColors.MENU_LISTING("""
                1) Place New Order
                2) View Favorites Menu
                3) Lookup A Receipt"""
                    + "\u001B[38;2;186;32;58m" +
                    "\n\n0) Exit Application");
            int command = inputValidityChecker(0, 3, "Please enter menu numbers only.");

            switch (command) {
                case 1 -> menuNewOrder();
                case 2 -> processFavoritesMenu();
                case 3 -> processReceiptLookup();
                case 0 -> {return;}
                default -> {}
            }
        }
    }

    private void menuNewOrder() {
        while (running) {

            TextColors.PAGE_HEADER("Place New Order");
            displayCart(Product.ShoppingCart);
            TextColors.INSTRUCT("What would you like to order today?");
            TextColors.MENU_LISTING("""
                    1) Sandwich
                    2) Chips
                    3) Drinks""");

            int maxOption = 4;
            if (Product.ShoppingCart.isEmpty()) {
                TextColors.MENU_LISTING(TextColors.BOLD_UNDERLINE + TextColors.commandYellow +
                        "4) View Signature Menu");
            } else {
                maxOption = 5;
                TextColors.MENU_LISTING(
                        TextColors.BOLD_UNDERLINE + TextColors.headerYellow +
                                "4) Go to Checkout\n" + TextColors.RESET +
                                TextColors.BOLD_UNDERLINE + TextColors.commandYellow +
                                "5) View Signature Menu");
            }
            TextColors.MENU_LISTING(TextColors.BOLD_UNDERLINE + TextColors.errorRed +
                    "0) Cancel Order");

            int command = TextColors.ENTER_YOUR_COMMAND();
            while (command < 0 || command > maxOption) {
                System.out.println(TextColors.ERROR("Please enter selections from menu only."));
                command = TextColors.ENTER_YOUR_COMMAND();
            }

            switch (command) {
                case 1 -> System.out.println("hi");
                case 2 -> processOrderChips();
                case 3 -> processOrderDrink();
                case 4 -> {
                    if (Product.ShoppingCart.isEmpty()) {
                        processSignatureMenu();
                    } else if (processCheckOut()){
                        return;
                    }
                }
                case 5 -> processSignatureMenu();
                case 0 -> processCancelOrder();
            }
        }
    }

    private void processSetBreadSizeTypeRequest() {
//        //Step 1: Choose Bread Size ]--------------------------------------------------------------------------------------------------------------------
//        //todo BONUS: add warning asking if user has allergies. Then only show safe ingredients.
//        TextColors.PAGE_HEADER("Build A New Sandwich");
//        int breadSize;
//
//        while (running) {
//            TextColors.INSTRUCT("What size of bread would you like?");
//            TextColors.MENU_LISTING("""
//                    1) Small   (4")
//                    2) Medium  (8")
//                    3) Large   (12")
//
//                    0) Cancel order""");
//
//            option = inputValidityChecker(0, 3, "Please enter size selections from menu only.");
//
//            switch (option) {
//                case 1, 2, 3 -> {
//                    breadSize = deli.updateBreadSize(option);
//                    breadPrice = Ingredients.getPriceForSize(selectedBread, option);
//                    running = false;   // exit the loop once a size is chosen
//                }
//                case 0 -> {
//                    return;
//                }
//            }
//            Ingredients breadType;
//            //Adjusts pricing based on selected bread size
//
//            inventory.increasePriceBySize(option);
//            TextColors.INSTRUCT("Select the type of bread you want:");
//
//            //loads menu
//            displayInventory(inventory.getBreads());
//
//            breadType = inputValidityChecker(inventory.getBreads(), "Please enter bread selections from menu only.");
//            SandwichBuild.add(breadType);
//        }
//    } //legacy method
    } //legacy method

    public void processSetMeatToppingsRequest() {//Step 3: Choose Meat Toppings]--------------------------------------------------------------------------------------------------------------------
//        Ingredients meatOption1;
//        Ingredients meatOption2;
//
//        Label that updates with input and previews sandwich order in header.
//        String orderPreview;
//        if (breadType.getId() == 4) {
//            orderPreview = "%d\" %s".formatted(breadSize, breadType.getName());
//        } else {
//            orderPreview = "%d\" %s Sandwich".formatted(breadSize, breadType.getName());
//        }
//
//        while (running) {
//            TextColors.PAGE_HEADER(orderPreview + ": Select Meat Toppings");
//            TextColors.INSTRUCT("Select a meat topping:");
//
//            //Shows meat menu for first selection
//            displayInventory(inventory.getMeats());
//
//            meatOption1 = inputValidityChecker(inventory.getMeats(), "Please enter meat selections from menu only.");
//
//            //Confirms selection and offers to add extra meat topping on sandwich.
//            TextColors.CONFIRM("You selected %s".formatted(meatOption1.getName()));
//            TextColors.INSTRUCT("Would you like to add extra %s to your sandwich? (+$%.2f)".formatted(meatOption1.getName(), meatOption1.getPriceExtra()));
//            TextColors.MENU_LISTING("""
//                    1) Yes
//                    2) Add another meat topping
//                    3) Change meat topping
//                    4) Go to cheese toppings
//
//                    0) Cancel order""");
//
//            option = inputValidityChecker(0, 4, "Please enter options from menu only.");
//
//        }
    } //legacy method

    private void processOrderChips() {
        TextColors.PAGE_HEADER("Order A Bag of Chips");

        while (running) {

            TextColors.INSTRUCT("Select a bag of chips to add to order:");
            displayInventory(Chips.getChipsInventory(), """
                    99) Remove Chips
                     0) Return to Main Menu"""); //todo fix 99

            displayCart(Chips.ChipsHolder);
            Chips chipsSelection = inputValidityChecker(Chips.getChipsInventory(), "Please enter chip selections from menu only.");

            if (chipsSelection == null) {
                Chips.ChipsHolder.clear();
                System.out.println();
                return;
            }
            chips.pickProduct(chipsSelection);

            TextColors.CONFIRM("\"%s\" has been added to cart!".formatted(chipsSelection.getName()));
//            try {
//                Thread.sleep(2000);
//            } catch (InterruptedException e) {
//                Thread.currentThread().interrupt();
//            }
            TextColors.PAGE_HEADER("Add Another Bag of Chips");
        }
    } //todo re-enable thread sleep when done

    private void processOrderDrink() {
        TextColors.PAGE_HEADER("Order A Drink");

        while (running) {
            TextColors.INSTRUCT("Select a drink to add to order:");
            displayInventory(Drink.getDrinksInventory(), """
                    99) Remove a drink from cart
                     0) Return to Main Menu"""); //todo fix 99

            displayCart(Drink.DrinksHolder);
            Drink drinkSelection = inputValidityChecker(Drink.getDrinksInventory(), "Please enter drink selections from menu only.");

            if (drinkSelection == null) {
                Drink.DrinksHolder.clear();
                System.out.println();
                return;
            }
            TextColors.PAGE_HEADER("%s: Select Cup Size".formatted(drinkSelection.getName()));
            TextColors.INSTRUCT("Select a drink size:");
            TextColors.MENU_LISTING("""
                    1) Small            ($2.00)
                    2) Medium           ($2.50)
                    3) Large            ($3.00)
                    """);

            int drinkSize = inputValidityChecker(1, 3, "Please enter size selections from menu only.");

            drink.getPriceForSize(drinkSelection, drinkSize);
            drink.pickProduct(drinkSelection);

            TextColors.CONFIRM("%s \"%s\" has been added to cart!".formatted(drinkSelection.getContainerSize(), drinkSelection.getName()));
//            try {
//                Thread.sleep(2000);
//            } catch (InterruptedException e) {
//                Thread.currentThread().interrupt();
//            }
            TextColors.PAGE_HEADER("Add Another Drink");
        }
    }

    private void processSignatureMenu() {
        System.out.println("Signature menu");



    }

    private void processFavoritesMenu() {

    }

    private boolean processCheckOut() {
        while (true) {
            TextColors.PAGE_HEADER("Checkout: Order Preview");
            TextColors.INSTRUCT("Review your current order:");
            displayCart(Product.ShoppingCart);

            BigDecimal subtotal = BigDecimal.ZERO;
            for (Product item : Product.ShoppingCart) {
                if (item instanceof Sandwich) {
                    subtotal = subtotal.add(item.getPriceTotal());
                } else {
                    subtotal = subtotal.add(item.getPriceTotal().multiply(BigDecimal.valueOf(item.getCartQuantity())));
                }
            }

            BigDecimal tax_rate = new BigDecimal("0.07");

            BigDecimal tax   = subtotal.multiply(tax_rate);
            BigDecimal total = subtotal.add(tax);

            System.out.println("-".repeat(57));
            System.out.printf("%sSubtotal:%s $%-39.2f%n", TextColors.BOLD, TextColors.RESET, subtotal);
            System.out.printf("%sTax:%s      $%-39.2f%n", TextColors.BOLD, TextColors.RESET, tax);
            System.out.printf("%sTotal:%s    $%-39.2f%n%n", TextColors.BOLD_UNDERLINE, TextColors.BOLD_UNDERLINE_OFF, total);

            TextColors.INSTRUCT("What would you like to do now?");
            TextColors.MENU_LISTING("""
                1) Proceed to payment
                2) Continue shopping
                
                0) Cancel order""");

            int option = inputValidityChecker(0, 2, "Please enter selections from menu only.");

            switch (option) {
                case 1 -> {
                    printer.completePurchase();
                    return true;
                }
                case 2 -> {
                    return false;
                }
                case 0 -> {
                    if (processCancelOrder()) {
                        return true;
                    }
                }
            }
        }
    }

    private boolean processCancelOrder() {
        TextColors.WARN("""
            Are you sure you want to cancel?
            This action cannot be undone.""");

        TextColors.MENU_LISTING("""
            1) Yes, cancel order.
            
            0) No, return to order review.""");

        int confirm = inputValidityChecker(0, 1, "Please enter selections from menu only.");

        if (confirm == 1) {
            for (Product item : Product.ShoppingCart) {
                item.setCartQuantity(0);
            }
            Product.ShoppingCart.clear();
            TextColors.CONFIRM("""
                Order cancelled.
                Returning to Main Menu...""");

            return true;
        }
        return false;
    }

    private void processReceiptLookup() {

    }

    private int inputValidityChecker(int minSelection, int maxSelection, String errorMessage) {
        while (true) {
            try {
                int option = TextColors.ENTER_YOUR_COMMAND();

                if (option < minSelection || option > maxSelection) {
                    throw new IllegalArgumentException(
                            TextColors.ERROR(errorMessage));
                }
                return option;

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public <T extends Product> T inputValidityChecker(ArrayList<T> list, String errorMessage) {
        while (true) {
            int option = TextColors.ENTER_YOUR_COMMAND();

            if (option == 0) {
                return null;
            }

            for (T item : list) {
                if (option == item.getId()) {
                    return item;
                }
            }
            System.out.println(errorMessage);
        }
    }

    public <T> void displayInventory(ArrayList<T> list, String exitMessage) {
        for (T item : list) {
            TextColors.MENU_LISTING(item);
        }
        TextColors.MENU_LISTING(TextColors.BOLD_UNDERLINE + "\n" + exitMessage);
    }
    public <T extends Product> void displayCart(ArrayList<T> cart) {
        if (cart.isEmpty()) {
            return;
        }

        System.out.println(TextColors.BOLD_UNDERLINE + "~ Shopping Cart ~" + TextColors.RESET);

        // Sandwiches
        int counter = 1;
        boolean labelPrinted = false;
        for (T item : cart) {
            if (item instanceof Sandwich) {
                if (!labelPrinted) {
                    System.out.println(TextColors.ITALIC + TextColors.UNDERLINE + "Sandwiches:" + TextColors.RESET);
                    labelPrinted = true;
                }
                String price = "$" + String.format("%.2f", item.getPriceTotal());
                System.out.printf("%2d) %-40s x %-2d| %6s%n", counter, item.getName(), 1, price);
                counter++;
            }
        }
        if (labelPrinted) {
            System.out.println();
        }

        // Chips
        counter = 1;
        labelPrinted = false;
        for (T item : cart) {
            if (item instanceof Chips) {
                if (!labelPrinted) {
                    System.out.println(TextColors.ITALIC + TextColors.UNDERLINE + "Chips:" + TextColors.RESET);
                    labelPrinted = true;
                }
                String price = "$" + String.format("%.2f", item.getPriceTotal());
                System.out.printf("%2d) %-40s x %-2d| %6s%n", counter, item.getName(), item.getCartQuantity(), price);
                counter++;
            }
        }
        if (labelPrinted) {
            System.out.println();
        }

        // Drinks
        counter = 1;
        labelPrinted = false;
        for (T item : cart) {
            if (item instanceof Drink) {
                if (!labelPrinted) {
                    System.out.println(TextColors.ITALIC + TextColors.UNDERLINE + "Drinks:" + TextColors.RESET);
                    labelPrinted = true;
                }
                String label = ((Drink) item).getContainerSize() + " " + item.getName();
                String price = "$" + String.format("%.2f", item.getPriceTotal());
                System.out.printf("%2d) %-40s x %-2d| %6s%n", counter, label, item.getCartQuantity(), price);
                counter++;
            }
        }
        if (labelPrinted) {
            System.out.println();
        }
    }
}
