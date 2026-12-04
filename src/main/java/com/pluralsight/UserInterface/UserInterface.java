package com.pluralsight.UserInterface;

import com.pluralsight.DeliDataManager.Ingredients;
import com.pluralsight.DeliDataManager.ReceiptPrinter;
import com.pluralsight.StoreProduct.Chips;
import com.pluralsight.StoreProduct.Drink;
import com.pluralsight.StoreProduct.Product;
import com.pluralsight.StoreProduct.Sandwich;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class UserInterface {
    private boolean running = true;
    private final Chips chips = new Chips();
    private final Drink drink = new Drink();

    public UserInterface() {
    }

    /**
     * Starts program by displaying title once, then entering Main Menu.
     */
    public void display() {
        Console.TITLE_LOGO();

        while (running) {
            Console.PAGE_HEADER("Main Menu");
            Console.INSTRUCT("Select an option to get started!");
            Console.MENU_LISTING("""
                    1) Place New Order
                    2) View Favorites Menu""");
            Console.MENU_LISTING(Console.BOLD_UNDERLINE + Console.errorRed +
                    "0) Exit Application");

            int command = inputValidityChecker(0, 2, "Please enter menu numbers only.");

            switch (command) {
                case 1 -> menuNewOrder();
                case 2 -> processFavoritesMenu();
                default -> {return;}
            }
        }
    }

    /**
     * User selects one of either Product to add to their order. Can also view a bonus Signature menu.
     */
    private void menuNewOrder() {
        while (running) {
            Console.PAGE_HEADER("Place New Order");
            displayCart(Product.ShoppingCart);
            Console.INSTRUCT("What would you like to order today?");
            Console.MENU_LISTING("""
                    1) Sandwich
                    2) Chips
                    3) Drinks""");

            // If shopping cart is empty, user cannot go to checkout.
            int maxOption = 4;
            if (Product.ShoppingCart.isEmpty()) {
                Console.MENU_LISTING(Console.BOLD_UNDERLINE + Console.commandYellow +
                        "4) View Signature Menu");
            } else {
                maxOption = 5;
                Console.MENU_LISTING(
                        Console.BOLD_UNDERLINE + Console.headerYellow +
                                "4) Go to Checkout\n" + Console.RESET +
                                Console.BOLD_UNDERLINE + Console.commandYellow +
                                "5) View Signature Menu");
            }
            Console.MENU_LISTING(Console.BOLD_UNDERLINE + Console.errorRed +
                    "0) Cancel order");

            int command = inputValidityChecker(0, maxOption, "Please enter selections from menu only.");


            switch (command) {
                case 1 -> processOrderSandwich();
                case 2 -> processOrderChips();
                case 3 -> processOrderDrink();

                //loading rest of menu
                case 4 -> {
                    if (Product.ShoppingCart.isEmpty()) {
                        processSignatureMenu();
                    } else if (processCheckOut()) {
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

    /**
     * Method for ordering a sandwich. Displays prompts and passes input to Sandwich pickProduct().
     */
    private void processOrderSandwich() {

        // Verify size first to update prices
        Console.PAGE_HEADER("Build A Sandwich");
        Console.INSTRUCT("Select the size of bread you want:");
        Console.MENU_LISTING("""
                1) Small    (4") $5.50
                2) Medium   (8") $7.00
                3) Large   (12") $8.50""");

        int breadSize = switch (inputValidityChecker(1, 3, "Please enter size selections from menu only.")) {
            case 1 -> 4;
            case 2 -> 8;
            default -> 12;
        };
        int sizeStep = breadSize / 4;

        String orderPreview = switch (breadSize) {
            case 4 -> "4\" ";
            case 8 -> "8\" ";
            default -> "12\" ";

        };

        // Select Bread type
        Console.PAGE_HEADER(orderPreview + "Bread Size Selected");
        Console.INSTRUCT("Select your bread:");
        displayIngredients(Ingredients.getBreads(), sizeStep, Console.BOLD_UNDERLINE + Console.errorRed + "0) Cancel order");
        Ingredients bread = inputValidityChecker(Ingredients.getBreads(),
                Console.ERROR("Please enter bread selections from menu only."));

        // Entering 0 will return null, letting you cancel your order.
        if (bread == null) {
            return;
        }

        // Select Toppings
        orderPreview = orderPreview + bread.getName();

        //processPickToppings usage for multiple toppings
        ArrayList<Ingredients> meats = processPickToppings(orderPreview + " Sandwich: Select Meat Toppings", Ingredients.getMeats(), sizeStep);
        boolean extraMeat = !meats.isEmpty() && askYesNo("\nWould you like extra meat?");

        ArrayList<Ingredients> cheeses = processPickToppings(orderPreview + " Sandwich: Select Cheese Toppings", Ingredients.getCheeses(), sizeStep);
        boolean extraCheese = !cheeses.isEmpty() && askYesNo("\nWould you like extra cheese?");

        ArrayList<Ingredients> toppings = processPickToppings(orderPreview + " Sandwich: Select Regular Toppings", Ingredients.getRegularToppings(), sizeStep);
        ArrayList<Ingredients> sauces = processPickToppings(orderPreview + " Sandwich: Select Sauces", Ingredients.getSauces(), sizeStep);

        // Toasted sandwich option
        boolean toasted = askYesNo("\nWould you like the sandwich toasted?");

        // Build Product to send to Sandwich's inherited pickProduct() method.
        Sandwich order = new Sandwich();
        order.setBreadSize(breadSize);
        order.setBread(bread);
        order.setMeats(meats);
        order.setCheeses(cheeses);
        order.setToppings(toppings);
        order.setSauces(sauces);
        order.setExtraMeat(extraMeat);
        order.setExtraCheese(extraCheese);
        order.setToasted(toasted);

        Product sandwich = new Sandwich().pickProduct(order);

        Product.ShoppingCart.add(sandwich);
        Console.CONFIRM("Sandwich has been added to cart!");
    }

    /**
     * Loop sequence for user to add multiple toppings, one of each.
     * @param title Header stating what ingredient is being added
     * @param options array containing the specific Ingredients (meat, cheese, others)
     * @param sizeStep used to display updated prices according to bread size
     * @return picked ingredients
     */
    private ArrayList<Ingredients> processPickToppings(String title, ArrayList<Ingredients> options, int sizeStep) {

        //Arrays used to temporarily remove ingredient option upon selection to prevent duplicates.
        ArrayList<Ingredients> available = new ArrayList<>(options);
        ArrayList<Ingredients> picked = new ArrayList<>();

        //List used to preserve ingredient IDs so they can be properly updated when one is removed/restored.
        int[] originalIds = new int[options.size()];
        for (int i = 0; i < options.size(); i++) {
            originalIds[i] = options.get(i).getId();
        }


        while (!available.isEmpty()) {
            Console.PAGE_HEADER(title);
            Console.INSTRUCT("""
                Select one option at a time.
                To skip topping, enter 0.""");

            //Shows user what they've picked so far
            if (!picked.isEmpty()) {
                StringBuilder selected = new StringBuilder("You selected: ");
                for (int i = 0; i < picked.size(); i++) {
                    if (i > 0) {
                        selected.append(", ");
                    }
                    selected.append(picked.get(i).getName());
                }
                Console.CONFIRM(selected.toString());
            }


            displayIngredients(available, sizeStep, "0) Done");
            Ingredients choice = inputValidityChecker(available,
                    Console.ERROR("Please enter selections from menu only."));

            if (choice == null) {
                break;
            }
            Ingredients.pickToppings(choice, available, picked);
        }

        if (available.isEmpty()) {
            Console.CONFIRM("All options selected!");
        }

        // restore original ids
        for (int i = 0; i < options.size(); i++) {
            options.get(i).setId(originalIds[i]);
        }
        return picked;
    }

    /**
     * Small helper for yes/no prompts (adding extra ingredients and toast sandwich).
     * @param question the prompt
     * @return boolean to perform action
     */
    private boolean askYesNo(String question) {
        Console.INSTRUCT(question);
        Console.MENU_LISTING("""
                1) Yes
                0) No""");

        int option = (inputValidityChecker(0, 1, "Please enter 1 or 0."));
        boolean proceed;
        if (option == 1) {
            proceed = true;
        } else {
            proceed = false;
        }
        return proceed;
    }

    /**
     * Method for ordering chips. Displays prompts and passes input to Chips pickProduct().
     */
    private void processOrderChips() {
        Console.PAGE_HEADER("Order A Bag of Chips");

        while (running) {

            Console.INSTRUCT("Select a bag of chips to add to order:");
            displayInventory(Chips.getChipsInventory(), "0) Return to Main Menu");

            displayCart(Chips.ChipsHolder);
            Chips chipsSelection = inputValidityChecker(Chips.getChipsInventory(), "Please enter chip selections from menu only.");

            if (chipsSelection == null) {
                Chips.ChipsHolder.clear();
                System.out.println();
                return;
            }
            chips.pickProduct(chipsSelection);

            Console.CONFIRM("\"%s\" has been added to cart!".formatted(chipsSelection.getName()));
            Console.PAGE_HEADER("Add Another Bag of Chips");
        }
    }

    /**
     * Method for ordering drinks. Displays prompts and passes input to Drink pickProduct().
     */
    private void processOrderDrink() {
        Console.PAGE_HEADER("Order A Drink");

        while (running) {
            Console.INSTRUCT("Select a drink to add to order:");
            displayInventory(Drink.getDrinksInventory(), "0) Return to Main Menu");

            displayCart(Drink.DrinksHolder);
            Drink drinkSelection = inputValidityChecker(Drink.getDrinksInventory(), "Please enter drink selections from menu only.");

            if (drinkSelection == null) {
                Drink.DrinksHolder.clear();
                System.out.println();
                return;
            }
            Console.PAGE_HEADER("%s: Select Cup Size".formatted(drinkSelection.getName()));
            Console.INSTRUCT("Select a drink size:");
            Console.MENU_LISTING("""
                    1) Small            ($2.00)
                    2) Medium           ($2.50)
                    3) Large            ($3.00)
                    """);

            int drinkSize = inputValidityChecker(1, 3, "Please enter size selections from menu only.");

            drink.getPriceForSize(drinkSelection, drinkSize);
            drink.pickProduct(drinkSelection);

            Console.CONFIRM("%s \"%s\" has been added to cart!".formatted(drinkSelection.getContainerSize(), drinkSelection.getName()));
            Console.PAGE_HEADER("Add Another Drink");
        }
    }

    /**
     * BONUS: Signature menu displays pre-built sandwich orders user can add to cart and purchase.
     */
    private void processSignatureMenu() {
        Console.PAGE_HEADER(Console.commandYellow + "SIGNATURE MENU");

        while (running) {
            ArrayList<Sandwich> signatures = ReceiptPrinter.loadSignatures();
            if (signatures.isEmpty()) {
                System.out.println(Console.ERROR("No signature sandwiches available."));
                return;
            }

            Console.INSTRUCT("Select one of our signature combos to add to cart!");

            StringBuilder listing = new StringBuilder();
            for (int i = 0; i < signatures.size(); i++) {
                listing.append(i + 1).append(") ").append(signatures.get(i).getName()).append("\n");
            }
            listing.append("\n0) Go Back");
            Console.MENU_LISTING(listing.toString());

            int choice = inputValidityChecker(0, signatures.size(), "Please enter selections from menu only.");
            if (choice == 0) {
                return;
            }

            Sandwich sandwich = signatures.get(choice - 1);
            Product.ShoppingCart.add(sandwich);
            Console.CONFIRM("\"%s\" has been added to cart!".formatted(sandwich.getName()));
        }
    }

    /**
     * ZEKKE BONUS: Favorite menu holds saved orders if requested at checkout to be reordered again in the future.
     */
    private void processFavoritesMenu() {
        ArrayList<Sandwich> favorites = ReceiptPrinter.loadFavorites();
        Console.PAGE_HEADER("Favorites Menu");

        if (favorites.isEmpty()) {
            Console.INSTRUCT("No favorites saved yet. Save a sandwich at checkout to see it here.");
            return;
        }

        Console.INSTRUCT("Select a favorite to add to your order:");
        String menu = "";
        for (int i = 0; i < favorites.size(); i++) {
            Sandwich fav = favorites.get(i);
            if (i > 0) {
                menu += "\n";
            }

            String sandwichLabel = " Sandwich";
            if (fav.getBread().getName().equals("Wrap")) {
                sandwichLabel = "";
            }

            menu += "%2d) %-40s $%.2f".formatted(i + 1,
                    fav.getBreadSize() + "\" " + fav.getBread().getName() + sandwichLabel, fav.getPriceTotal());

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
        Console.MENU_LISTING(menu);
        Console.MENU_LISTING(Console.BOLD_UNDERLINE + "\n0) Return to Main Menu");

        int choice = inputValidityChecker(0, favorites.size(), "Please enter selections from menu only.");
        if (choice == 0) {
            return;
        }

        Product copy = new Sandwich().pickProduct(favorites.get(choice - 1));
        Product.ShoppingCart.add(copy);
        Console.CONFIRM("Favorite added to cart!");
        menuNewOrder();   // go straight to the order screen
    }

    private boolean processCheckOut() {
        while (true) {
            Console.PAGE_HEADER("Checkout: Order Preview");
            Console.INSTRUCT("Review your current order:");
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

            BigDecimal tax = subtotal.multiply(tax_rate);
            BigDecimal total = subtotal.add(tax);

            System.out.println("-".repeat(57));
            System.out.printf("%sSubtotal:%s $%-39.2f%n", Console.BOLD, Console.RESET, subtotal);
            System.out.printf("%sTax:%s      $%-39.2f%n", Console.BOLD, Console.RESET, tax);
            System.out.printf("%sTotal:%s    $%-39.2f%n%n", Console.BOLD_UNDERLINE, Console.BOLD_UNDERLINE_OFF, total);

            Console.INSTRUCT("What would you like to do now?");
            Console.MENU_LISTING("""
                    1) Proceed to payment
                    2) Continue shopping
                    """);
            Console.MENU_LISTING(Console.BOLD_UNDERLINE + Console.errorRed +
                    "0) Cancel order");

            int option = inputValidityChecker(0, 2, "Please enter selections from menu only.");

            switch (option) {
                case 1 -> {
                    ReceiptPrinter.saveReceipt(Product.ShoppingCart);
                    ArrayList<Sandwich> favorites = ReceiptPrinter.loadFavorites();

                    for (Product item : Product.ShoppingCart) {
                        if (!(item instanceof Sandwich sandwich)) {
                            continue;
                        }

                        boolean alreadyFavorite = false;
                        for (Sandwich fav : favorites) {
                            boolean same = fav.getBreadSize() == sandwich.getBreadSize()
                                    && fav.getBread().getName().equals(sandwich.getBread().getName())
                                    && fav.isExtraMeat() == sandwich.isExtraMeat()
                                    && fav.isExtraCheese() == sandwich.isExtraCheese()
                                    && fav.isToasted() == sandwich.isToasted();

                            List<ArrayList<Ingredients>> favGroups = List.of(fav.getMeats(), fav.getCheeses(),
                                    fav.getToppings(), fav.getSauces());
                            List<ArrayList<Ingredients>> newGroups = List.of(sandwich.getMeats(), sandwich.getCheeses(),
                                    sandwich.getToppings(), sandwich.getSauces());

                            for (int g = 0; g < 4 && same; g++) {
                                same = favGroups.get(g).stream().map(Ingredients::getName).toList()
                                        .equals(newGroups.get(g).stream().map(Ingredients::getName).toList());
                            }

                            if (same) {
                                alreadyFavorite = true;
                                break;
                            }
                        }

                        String sandwichLabel = " Sandwich";
                        if (sandwich.getBread().getName().equals("Wrap")) {
                            sandwichLabel = "";
                        }

                        if (!alreadyFavorite && askYesNo("Save your " + sandwich.getBreadSize() + "\" "
                                + sandwich.getBread().getName() + sandwichLabel + " to favorites?")) {
                            ReceiptPrinter.saveFavorites(sandwich, favorites);
                        }
                    }

                    Console.CONFIRM("""
            Purchase Completed!
            Have a great day!""");
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }

                    for (Product item : Product.ShoppingCart) {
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
            return false;
        }
    }

    private boolean processCancelOrder() {
        Console.WARN("""
                Are you sure you want to cancel?
                This action cannot be undone.""");

        Console.MENU_LISTING("""
                1) Yes, cancel order.
                
                0) No, return to order review.""");

        int confirm = inputValidityChecker(0, 1, "Please enter selections from menu only.");

        if (confirm == 1) {
            for (Product item : Product.ShoppingCart) {
                item.setCartQuantity(0);
            }
            Product.ShoppingCart.clear();
            Console.CONFIRM("""
                    Order cancelled.
                    Returning to Main Menu...""");
            return true;
        }
        return false;
    }

    /**
     * Exception Handler for Input: reads int menu input and throws exception if input is not an available option.
     * Method doesn't end until valid input is entered.
     * @param minSelection lowest int menu number (usually 0 for exiting)
     * @param maxSelection highest int menu number
     * @param errorMessage specific error message for menu
     * @return validated input
     */
    private int inputValidityChecker(int minSelection, int maxSelection, String errorMessage) {
        while (true) {
            try {
                int option = Console.ENTER_YOUR_COMMAND();

                if (option < minSelection || option > maxSelection) {
                    throw new IllegalArgumentException(
                            Console.ERROR(errorMessage));
                }
                return option;

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    /**
     * OVERLOADED Exception Handler: reads int menu input and compares it to a Product's ID to send back.
     * Method doesn't end until it can pick a matching ingredient.
     * @param list Product list (Ingredient, Chips, Drink)
     * @param errorMessage custom error message
     * @return Product with equating ID
     * @param <T> the different Product classes (besides Sandwich)
     */
    public <T extends Product> T inputValidityChecker(ArrayList<T> list, String errorMessage) {
        while (true) {
            int option = Console.ENTER_YOUR_COMMAND();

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

    /**
     * Iterates through Chips and Drinks inventory.
     * @param list the array holding the Chips or Drink Products
     * @param exitMessage menu option that exits menu
     * @param <T> meant to take only either Chips or Drink
     */
    public <T> void displayInventory(ArrayList<T> list, String exitMessage) {
        for (T item : list) {
            Console.MENU_LISTING(item);
        }
        Console.MENU_LISTING(Console.BOLD_UNDERLINE + "\n" + exitMessage);
    }

    /**
     * Iterates only through Ingredients inventory
     * @param list takes in only Ingredients
     * @param sizeStep passed-in bread size int used for Ingredients.getPriceForSize to update pricing.
     * @param exitMessage menu option that exits menu
     */
    private void displayIngredients(ArrayList<Ingredients> list, int sizeStep, String exitMessage) {
        for (Ingredients item : list) {
            BigDecimal price = Ingredients.getPriceForSize(item, sizeStep);
            String line = "%2d) %-44s(%3d cal.)%12s".formatted(
                    item.getId(), item.getName(), item.getCalories(), "$" + String.format("%.2f", price));

            Console.MENU_LISTING((Object) line);
        }
        Console.MENU_LISTING(Console.BOLD_UNDERLINE + "\n" + exitMessage);
    }

    /**
     * Displays current shopping cart, tracking all items added.
     * The Product menus have a unique cart that only shows Products of that class being added. Resets when returning to New Order.
     * @param cart takes in Product.ShoppingCart or Product holder arrays.
     * @param <T> can take in any of the Product child objects.
     */
    public <T extends Product> void displayCart(ArrayList<T> cart) {
        if (cart.isEmpty()) {
            return;
        }

        System.out.println(Console.BOLD_UNDERLINE + "~ Shopping Cart ~" + Console.RESET);

        // Sandwiches
        int counter = 1;
        boolean labelPrinted = false;
        for (T item : cart) {
            if (item instanceof Sandwich sandwich) {
                if (!labelPrinted) {
                    System.out.println(Console.ITALIC + Console.UNDERLINE + "Sandwiches:" + Console.RESET);
                    labelPrinted = true;
                }

                int step = sandwich.getBreadSize() / 4;

                String sandwichLabel = " Sandwich";
                if (sandwich.getBread().getName().equals("Wrap")) {
                    sandwichLabel = "";
                }

                String name = sandwich.getBreadSize() + "\" " + sandwich.getBread().getName() + sandwichLabel;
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
                    System.out.println(Console.ITALIC + Console.UNDERLINE + "Chips:" + Console.RESET);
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
                    System.out.println(Console.ITALIC + Console.UNDERLINE + "Drinks:" + Console.RESET);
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
