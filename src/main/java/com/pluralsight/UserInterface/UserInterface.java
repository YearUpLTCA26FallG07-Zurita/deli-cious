package com.pluralsight.UserInterface;

import com.pluralsight.DeliDataManager.Ingredients;
import com.pluralsight.DeliDataManager.ReceiptPrinter;
import com.pluralsight.DeliDataManager.SignatureMenu;
import com.pluralsight.StoreProduct.Chips;
import com.pluralsight.StoreProduct.Drink;
import com.pluralsight.StoreProduct.Product;
import com.pluralsight.StoreProduct.Sandwich;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class UserInterface {
    public static ArrayList<Sandwich> favorites = new ArrayList<>();
    private boolean running = true;
    private final Ingredients inventory = new Ingredients();
    private final Chips chips = new Chips();
    private final Sandwich deli = new Sandwich();
    private final Drink drink = new Drink();
    private final ReceiptPrinter printer = new ReceiptPrinter();

    public UserInterface() {
    }

    private void init() {
        ReceiptPrinter.loadFavorites();
        favorites = ReceiptPrinter.loadFavorites();
    }

    public void display() {
        TextColors.TITLE_LOGO();
        init();

        while (running) {
            TextColors.PAGE_HEADER("Main Menu");
            TextColors.INSTRUCT("Select an option to get started!");
            TextColors.MENU_LISTING("""
                1) Place New Order
                2) View Favorites Menu
                3) Lookup A Receipt""");
            TextColors.MENU_LISTING(TextColors.BOLD_UNDERLINE + TextColors.errorRed +
                    "0) Exit Application");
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
                    "0) Cancel order");

            int command = TextColors.ENTER_YOUR_COMMAND();
            while (command < 0 || command > maxOption) {
                System.out.println(TextColors.ERROR("Please enter selections from menu only."));
                command = TextColors.ENTER_YOUR_COMMAND();
            }

            switch (command) {
                case 1 -> processOrderSandwich();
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
                case 0 -> {
                    if (Product.ShoppingCart.isEmpty() || processCancelOrder()) {
                        return;
                    }
                }
            }
        }
    }

    private void processOrderSandwich() {
        // Size
        TextColors.PAGE_HEADER("Build A Sandwich");
        TextColors.INSTRUCT("Select the size of bread you want:");
        TextColors.MENU_LISTING("""
            1) Small    (4\") $5.50
            2) Medium   (8\") $7.00
            3) Large   (12\") $8.50""");

        int breadSize = switch (inputValidityChecker(1, 3, "Please enter size selections from menu only.")) {
            case 1 -> 4;
            case 2 -> 8;
            default -> 12;
        };
        int sizeStep = breadSize / 4;   // 4" → 1, 8" → 2, 12" → 3

        String sizeLabel = switch (breadSize) {
            case 4 -> "4\" ";
            case 8 -> "8\" ";
            default -> "12\" ";

        };

        String orderPreview = sizeLabel;
        // Bread
        TextColors.PAGE_HEADER(orderPreview + "Bread Size Selected");
        TextColors.INSTRUCT("Select your bread:");
        displayIngredients(Ingredients.getBreads(), sizeStep, TextColors.BOLD_UNDERLINE + TextColors.errorRed + "0) Cancel order");
        Ingredients bread = inputValidityChecker(Ingredients.getBreads(),
                TextColors.ERROR("Please enter bread selections from menu only."));

        if (bread == null) {
            return;
        }

        // Toppings
        orderPreview = orderPreview + bread.getName();
        ArrayList<Ingredients> meats = pickToppings(orderPreview + " Sandwich: Select Meat Toppings", Ingredients.getMeats(), sizeStep);
        boolean extraMeat = !meats.isEmpty() && askYesNo("\nWould you like extra meat?");

        ArrayList<Ingredients> cheeses = pickToppings(orderPreview + " Sandwich: Select Cheese Toppings", Ingredients.getCheeses(), sizeStep);
        boolean extraCheese = !cheeses.isEmpty() && askYesNo("\nWould you like extra cheese?");

        ArrayList<Ingredients> toppings = pickToppings(orderPreview + " Sandwich: Select Regular Toppings", Ingredients.getRegularToppings(), sizeStep);
        ArrayList<Ingredients> sauces = pickToppings(orderPreview + " Sandwich: Select Sauces", Ingredients.getSauces(), sizeStep);

        boolean toasted = askYesNo("\nWould you like the sandwich toasted?");

        // Build and add to cart
        Sandwich sandwich = new Sandwich();
        sandwich.setBreadSize(breadSize);
        sandwich.setBread(bread);
        sandwich.setMeats(meats);
        sandwich.setCheeses(cheeses);
        sandwich.setToppings(toppings);
        sandwich.setSauces(sauces);
        sandwich.setExtraMeat(extraMeat);
        sandwich.setExtraCheese(extraCheese);
        sandwich.setToasted(toasted);

        Product.ShoppingCart.add(sandwich);
        TextColors.CONFIRM("Sandwich has been added to cart!");
    }

    private ArrayList<Ingredients> pickToppings(String title, ArrayList<Ingredients> options, int sizeStep) {
        ArrayList<Ingredients> available = new ArrayList<>(options);
        ArrayList<Ingredients> picked = new ArrayList<>();

        int[] originalIds = new int[options.size()];
        for (int i = 0; i < options.size(); i++) {
            originalIds[i] = options.get(i).getId();
        }

        while (!available.isEmpty()) {
            renumber(available);

            TextColors.PAGE_HEADER(title);
            TextColors.INSTRUCT("""
                Select one option at a time.
                To skip topping, enter 0.""");

            if (!picked.isEmpty()) {
                StringBuilder selected = new StringBuilder("You selected: ");
                for (int i = 0; i < picked.size(); i++) {
                    if (i > 0) {
                        selected.append(", ");
                    }
                    selected.append(picked.get(i).getName());
                }
                TextColors.CONFIRM(String.valueOf(selected));
            }

            displayIngredients(available, sizeStep, "0) Done");
            Ingredients choice = inputValidityChecker(available,
                    TextColors.ERROR("Please enter selections from menu only."));

            if (choice == null) {
                break;
            }
            picked.add(choice);
            available.remove(choice);
        }

        if (available.isEmpty()) {
            TextColors.CONFIRM("All options selected!");
        }

        for (int i = 0; i < options.size(); i++) {
            options.get(i).setId(originalIds[i]);
        }
        return picked;
    }

    private void renumber(ArrayList<Ingredients> list) {
        for (int i = 0; i < list.size(); i++) {
            list.get(i).setId(i + 1);
        }
    }

    private boolean askYesNo(String question) {
        TextColors.INSTRUCT(question);
        TextColors.MENU_LISTING("""
            1) Yes
            0) No""");

        int option =  (inputValidityChecker(0, 1, "Please enter 1 or 0."));
            boolean proceed;
            if (option == 1) {
                proceed = true;
            } else {
                proceed = false;
            }
         return proceed;
        }

    private void processOrderChips() {
        TextColors.PAGE_HEADER("Order A Bag of Chips");

        while (running) {

            TextColors.INSTRUCT("Select a bag of chips to add to order:");
            displayInventory(Chips.getChipsInventory(), "0) Return to Main Menu");

            displayCart(Chips.ChipsHolder);
            Chips chipsSelection = inputValidityChecker(Chips.getChipsInventory(), "Please enter chip selections from menu only.");

            if (chipsSelection == null) {
                Chips.ChipsHolder.clear();
                System.out.println();
                return;
            }
            chips.pickProduct(chipsSelection);

            TextColors.CONFIRM("\"%s\" has been added to cart!".formatted(chipsSelection.getName()));
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            TextColors.PAGE_HEADER("Add Another Bag of Chips");
        }
    } //todo re-enable thread sleep when done

    private void processOrderDrink() {
        TextColors.PAGE_HEADER("Order A Drink");

        while (running) {
            TextColors.INSTRUCT("Select a drink to add to order:");
            displayInventory(Drink.getDrinksInventory(), "0) Return to Main Menu");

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
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            TextColors.PAGE_HEADER("Add Another Drink");
        }
    }

    private void processSignatureMenu() {
        System.out.println("Signature menu");
        TextColors.PAGE_HEADER(TextColors.commandYellow + "SIGNATURE MENU");

        while (running) {
            TextColors.INSTRUCT("Select one of our signature combos to add to cart!");
            TextColors.MENU_LISTING("""
                    1) American Boy
                    2) The Meat Mountain
                    3) The Cheese++
                    4) El Isaelito
                    
                    0) Go Back""");

            int choice = inputValidityChecker(0, 4, "Please enter selections from menu only.");
            if (choice == 0) {
                return;
            }

            SignatureMenu sandwich = new SignatureMenu(choice);
            Product.ShoppingCart.add(sandwich);
            TextColors.CONFIRM("\"%s\" has been added to cart!".formatted(sandwich.getName()));
        }
    }

    private void processFavoritesMenu() {
        TextColors.PAGE_HEADER("Favorites Menu");

        if (favorites.isEmpty()) {
            TextColors.INSTRUCT("No favorites saved yet. Save a sandwich at checkout to see it here.");
            return;
        }

        TextColors.INSTRUCT("Select a favorite to add to your order:");
        String menu = "";
        for (int i = 0; i < favorites.size(); i++) {
            Sandwich fav = favorites.get(i);
            if (i > 0) {
                menu += "\n";
            }
            menu += "%2d) %-40s $%.2f".formatted(i + 1,
                    fav.getBreadSize() + "\" " + fav.getBread().getName() + " Sandwich", fav.getPriceTotal());

            String details = "";
            for (ArrayList<Ingredients> group : List.of(fav.getMeats(), fav.getCheeses(), fav.getToppings(), fav.getSauces())) {
                for (Ingredients ingredient : group) {
                    if (!details.isEmpty()) {
                        details += ", ";
                    }
                    details += ingredient.getName();
                }
            }
            if (fav.isToasted()) {
                details += ", Toasted";
            }
            menu += "\n     " + details;
        }
        TextColors.MENU_LISTING(menu);
        TextColors.MENU_LISTING(TextColors.BOLD_UNDERLINE + "\n0) Return to Main Menu");

        int choice = inputValidityChecker(0, favorites.size(), "Please enter selections from menu only.");
        if (choice == 0) {
            return;
        }

        // Add a fresh copy so the saved favorite never changes
        Sandwich fav = favorites.get(choice - 1);
        Sandwich copy = new Sandwich();
        copy.setBreadSize(fav.getBreadSize());
        copy.setBread(fav.getBread());
        copy.setMeats(new ArrayList<>(fav.getMeats()));
        copy.setCheeses(new ArrayList<>(fav.getCheeses()));
        copy.setToppings(new ArrayList<>(fav.getToppings()));
        copy.setSauces(new ArrayList<>(fav.getSauces()));
        copy.setExtraMeat(fav.isExtraMeat());
        copy.setExtraCheese(fav.isExtraCheese());
        copy.setToasted(fav.isToasted());

        Product.ShoppingCart.add(copy);
        TextColors.CONFIRM("Favorite added to cart!");
        menuNewOrder();   // go straight to the order screen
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
                """);
            TextColors.MENU_LISTING(TextColors.BOLD_UNDERLINE + TextColors.errorRed +
                    "0) Cancel order");

            int option = inputValidityChecker(0, 2, "Please enter selections from menu only.");

            switch (option) {
                case 1 -> {
                    printer.saveReceipt(Product.ShoppingCart);
                    for (Product item : Product.ShoppingCart) {
                        if (item instanceof Sandwich s && askYesNo("Save your " + s.getBreadSize() + "\" "
                                + s.getBread().getName() + " Sandwich to favorites?")) {

                            String line = s.getBreadSize() + "|" + s.getBread().getId() + "|";
                            for (ArrayList<Ingredients> group : List.of(s.getMeats(), s.getCheeses(), s.getToppings(), s.getSauces())) {
                                String ids = "";
                                for (Ingredients ingredient : group) {
                                    if (!ids.isEmpty()) {
                                        ids += ",";
                                    }
                                    ids += ingredient.getId();
                                }
                                line += ids + "|";
                            }
                            line += s.isExtraMeat() + "|" + s.isExtraCheese() + "|" + s.isToasted();

                            try (BufferedWriter writer = new BufferedWriter(new FileWriter("favorites.txt", true))) {
                                writer.write(line);
                                writer.newLine();
                                favorites.add(s);
                            } catch (IOException e) {
                                System.out.println(TextColors.ERROR("Could not save favorite."));
                            }
                        }
                    }
                    TextColors.CONFIRM("""
                            Purchase Completed!
                            Have a great day!""");
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    for (Product item : Product.ShoppingCart){
                        item.setCartQuantity(0);
                    }
                    Product.ShoppingCart.clear();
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
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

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
    private void displayIngredients(ArrayList<Ingredients> list, int sizeStep, String exitMessage) {
        for (Ingredients item : list) {
            BigDecimal price = Ingredients.getPriceForSize(item, sizeStep);
            String line = "%2d) %-44s(%3d cal.)%12s".formatted(
                    item.getId(), item.getName(), item.getCalories(), "$" + String.format("%.2f", price));

            TextColors.MENU_LISTING((Object) line);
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
            if (item instanceof Sandwich sandwich) {
                if (!labelPrinted) {
                    System.out.println(TextColors.ITALIC + TextColors.UNDERLINE + "Sandwiches:" + TextColors.RESET);
                    labelPrinted = true;
                }

                int step = sandwich.getBreadSize() / 4;
                String name = sandwich.getBreadSize() + "\" " + sandwich.getBread().getName() + " Sandwich";
                System.out.printf("%2d) %-40s x %-2d| %6s%n", counter, name, 1,
                        "$" + String.format("%.2f", sandwich.getPriceTotal()));

                ArrayList<Ingredients> parts = new ArrayList<>();
                parts.add(sandwich.getBread());
                parts.addAll(sandwich.getMeats());
                parts.addAll(sandwich.getCheeses());
                parts.addAll(sandwich.getToppings());
                parts.addAll(sandwich.getSauces());

                for (Ingredients part : parts) {
                    BigDecimal partPrice = Ingredients.getPriceForSize(part, step);
                    if (partPrice.compareTo(BigDecimal.ZERO) == 0) {
                        System.out.println(" - " + part.getName());
                    } else {
                        System.out.printf(" - %-46s| %6s%n", part.getName(), "$" + String.format("%.2f", partPrice));
                    }
                }
                if (sandwich.isExtraMeat()) {
                    Ingredients meat = sandwich.getMeats().get(0);
                    System.out.printf(" - %-46s| %6s%n", "EXTRA " + meat.getName(),
                            "$" + String.format("%.2f", meat.getPriceExtra().multiply(BigDecimal.valueOf(step))));
                }
                if (sandwich.isExtraCheese()) {
                    Ingredients cheese = sandwich.getCheeses().get(0);
                    System.out.printf(" - %-46s| %6s%n", "EXTRA " + cheese.getName(),
                            "$" + String.format("%.2f", cheese.getPriceExtra().multiply(BigDecimal.valueOf(step))));
                }
                if (sandwich.isToasted()) {
                    System.out.println(" - Toasted");
                }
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
