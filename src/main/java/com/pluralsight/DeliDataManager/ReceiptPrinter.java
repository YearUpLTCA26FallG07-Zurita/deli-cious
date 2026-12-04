package com.pluralsight.DeliDataManager;

import com.pluralsight.StoreProduct.Chips;
import com.pluralsight.StoreProduct.Drink;
import com.pluralsight.StoreProduct.Product;
import com.pluralsight.StoreProduct.Sandwich;
import com.pluralsight.UserInterface.TextColors;
import java.io.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ReceiptPrinter {

    private static final DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

    public static void saveReceipt(ArrayList<Product> cart) {
        String fileName = "receipts/" + LocalDateTime.now().format(format) + ".txt";

        try (BufferedWriter receipt = new BufferedWriter(new FileWriter(fileName))) {
            BigDecimal subtotal = BigDecimal.ZERO;

            for (Product item : cart) {
                if (item instanceof Sandwich sandwich) {
                    receipt.write(describe(sandwich) + "  $%.2f".formatted(sandwich.getPriceTotal()));
                    subtotal = subtotal.add(sandwich.getPriceTotal());
                } else {
                    receipt.write(item.toString());
                    subtotal = subtotal.add(item.getPriceTotal().multiply(BigDecimal.valueOf(item.getCartQuantity())));
                }
                receipt.newLine();
            }

            BigDecimal tax = subtotal.multiply(new BigDecimal("0.07"));
            BigDecimal total = subtotal.add(tax);

            receipt.newLine();
            receipt.write("SUBTOTAL: $%.2f".formatted(subtotal));
            receipt.newLine();
            receipt.write("TAX:      $%.2f".formatted(tax));
            receipt.newLine();
            receipt.write("TOTAL:    $%.2f".formatted(total));
            receipt.newLine();

        } catch (IOException e) {
            System.out.println("There was an error writing file.");
        }
    }

    private static String describe(Sandwich s) {
        StringBuilder sb = new StringBuilder(s.getBreadSize() + "\" " + s.getBread().getName());

        ArrayList<Ingredients> parts = new ArrayList<>();
        parts.addAll(s.getMeats());
        parts.addAll(s.getCheeses());
        parts.addAll(s.getToppings());
        parts.addAll(s.getSauces());

        for (Ingredients part : parts) {
            sb.append(", ").append(part.getName());
        }
        if (s.isExtraMeat()) {
            sb.append(", Extra Meat");
        }
        if (s.isExtraCheese()) {
            sb.append(", Extra Cheese");
        }
        if (s.isToasted()) {
            sb.append(", Toasted");
        }
        return sb.toString();
    }

    public static void receiptLookup(String fileName) {
        try (BufferedReader reader = new BufferedReader(new FileReader("receipts/" + fileName))) {

            for (Product item : Product.ShoppingCart) {
                item.setCartQuantity(0);
            }
            Product.ShoppingCart.clear();

            String section = "";
            Sandwich current = null;
            String line;

            while ((line = reader.readLine()) != null) {
                String trimmed = line.trim();

                if (trimmed.startsWith("--")) {
                    break;
                }
                if (trimmed.equals("Sandwiches:") || trimmed.equals("Chips:") || trimmed.equals("Drinks:")) {
                    section = trimmed;
                    continue;
                }


                if (trimmed.matches("\\d+\\).*")) {
                    String name = trimmed.substring(trimmed.indexOf(") ") + 2, trimmed.lastIndexOf(" x ")).trim();
                    int quantity = Integer.parseInt(
                            trimmed.substring(trimmed.lastIndexOf(" x ") + 3, trimmed.indexOf("|")).trim());

                    switch (section) {
                        case "Sandwiches:" -> {
                            if (name.contains(": ")) {
                                name = name.substring(name.indexOf(": ") + 2);
                            }
                            current = new Sandwich();
                            current.setBreadSize(Integer.parseInt(name.substring(0, name.indexOf('"'))));
                            Product.ShoppingCart.add(current);
                        }
                        case "Chips:" -> {
                            for (Chips chip : Chips.getChipsInventory()) {
                                if (chip.getName().equals(name)) {
                                    chip.setCartQuantity(quantity);
                                    Product.ShoppingCart.add(chip);
                                }
                            }
                        }
                        case "Drinks:" -> {
                            String size = name.substring(0, name.indexOf(' '));
                            String drinkName = name.substring(name.indexOf(' ') + 1);
                            for (Drink drink : Drink.getDrinksInventory()) {
                                if (drink.getName().equals(drinkName)) {
                                    drink.getPriceForSize(drink, switch (size) {
                                        case "Small" -> 1;
                                        case "Medium" -> 2;
                                        default -> 3;
                                    });
                                    drink.setCartQuantity(quantity);
                                    Product.ShoppingCart.add(drink);
                                }
                            }
                        }
                    }


                } else if (trimmed.startsWith("- ") && current != null) {
                    String part = trimmed.substring(2);
                    if (part.contains("|")) {
                        part = part.substring(0, part.indexOf("|"));
                    }
                    part = part.trim();

                    if (part.equals("Toasted")) {
                        current.setToasted(true);
                        continue;
                    }
                    boolean extra = part.startsWith("EXTRA ");
                    if (extra) {
                        part = part.substring(6);
                    }

                    if (current.getBread() == null) {
                        for (Ingredients bread : Ingredients.getBreads()) {
                            if (bread.getName().equals(part)) {
                                current.setBread(bread);
                            }
                        }
                        continue;
                    }
                    for (Ingredients meat : Ingredients.getMeats()) {
                        if (meat.getName().equals(part)) {
                            if (extra) current.setExtraMeat(true);
                            else current.getMeats().add(meat);
                        }
                    }
                    for (Ingredients cheese : Ingredients.getCheeses()) {
                        if (cheese.getName().equals(part)) {
                            if (extra) current.setExtraCheese(true);
                            else current.getCheeses().add(cheese);
                        }
                    }
                    for (Ingredients topping : Ingredients.getRegularToppings()) {
                        if (topping.getName().equals(part)) {
                            current.getToppings().add(topping);
                        }
                    }
                    for (Ingredients sauce : Ingredients.getSauces()) {
                        if (sauce.getName().equals(part)) {
                            current.getSauces().add(sauce);
                        }
                    }
                }
            }
            TextColors.CONFIRM("Receipt loaded into cart!");

        } catch (IOException e) {
            TextColors.ERROR("Receipt not found.");
        }
    }

    public static ArrayList<Sandwich> loadFavorites() {
        ArrayList<Sandwich> favorites = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("favorites.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }

                String[] parts = line.split("\\|", -1);

                Sandwich fav = new Sandwich();
                fav.setBreadSize(Integer.parseInt(parts[0]));

                for (Ingredients bread : Ingredients.getBreads()) {
                    if (bread.getName().equals(parts[1])) {
                        fav.setBread(bread);
                    }
                }

                List<ArrayList<Ingredients>> sources = List.of(Ingredients.getMeats(), Ingredients.getCheeses(),
                        Ingredients.getRegularToppings(), Ingredients.getSauces());
                List<ArrayList<Ingredients>> targets = List.of(fav.getMeats(), fav.getCheeses(),
                        fav.getToppings(), fav.getSauces());

                for (int g = 0; g < 4; g++) {
                    for (String name : parts[g + 2].split(",")) {
                        for (Ingredients ingredient : sources.get(g)) {
                            if (ingredient.getName().equals(name)) {
                                targets.get(g).add(ingredient);
                            }
                        }
                    }
                }

                fav.setExtraMeat(Boolean.parseBoolean(parts[6]));
                fav.setExtraCheese(Boolean.parseBoolean(parts[7]));
                fav.setToasted(Boolean.parseBoolean(parts[8]));
                favorites.add(fav);
            }
        } catch (IOException e) {
        }
        return favorites;
    }
}