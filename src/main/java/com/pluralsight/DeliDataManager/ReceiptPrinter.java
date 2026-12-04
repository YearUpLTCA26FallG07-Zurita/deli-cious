package com.pluralsight.DeliDataManager;

import com.pluralsight.StoreProduct.Chips;
import com.pluralsight.StoreProduct.Drink;
import com.pluralsight.StoreProduct.Product;
import com.pluralsight.StoreProduct.Sandwich;
import com.pluralsight.UserInterface.Console;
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
        StringBuilder out = new StringBuilder();
        BigDecimal subtotal = BigDecimal.ZERO;

        out.append("~ Receipt ~\n");
        out.append(LocalDateTime.now().format(DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a"))).append("\n\n");

        // Sandwiches
        int counter = 1;
        boolean labelPrinted = false;
        for (Product item : cart) {
            if (item instanceof Sandwich sandwich) {
                if (!labelPrinted) {
                    out.append("Sandwiches:\n");
                    labelPrinted = true;
                }

                int step = sandwich.getBreadSize() / 4;
                String sandwichLabel = " Sandwich";
                if (sandwich.getBread().getName().equals("Wrap")) {
                    sandwichLabel = "";
                }
                String name = sandwich.getBreadSize() + "\" " + sandwich.getBread().getName() + sandwichLabel;
                out.append("%2d) %-40s x %-2d| %6s%n".formatted(counter, name, 1,
                        "$" + String.format("%.2f", sandwich.getPriceTotal())));

                ArrayList<Ingredients> parts = new ArrayList<>();
                parts.add(sandwich.getBread());
                parts.addAll(sandwich.getMeats());
                parts.addAll(sandwich.getCheeses());
                parts.addAll(sandwich.getToppings());
                parts.addAll(sandwich.getSauces());

                for (Ingredients part : parts) {
                    BigDecimal partPrice = Ingredients.getPriceForSize(part, step);
                    if (partPrice.compareTo(BigDecimal.ZERO) == 0) {
                        out.append(" - ").append(part.getName()).append("\n");
                    } else {
                        out.append(" - %-46s| %6s%n".formatted(part.getName(),
                                "$" + String.format("%.2f", partPrice)));
                    }
                }
                if (sandwich.isExtraMeat()) {
                    Ingredients meat = sandwich.getMeats().get(0);
                    out.append(" - %-46s| %6s%n".formatted("EXTRA " + meat.getName(),
                            "$" + String.format("%.2f", meat.getPriceExtra().multiply(BigDecimal.valueOf(step)))));
                }
                if (sandwich.isExtraCheese()) {
                    Ingredients cheese = sandwich.getCheeses().get(0);
                    out.append(" - %-46s| %6s%n".formatted("EXTRA " + cheese.getName(),
                            "$" + String.format("%.2f", cheese.getPriceExtra().multiply(BigDecimal.valueOf(step)))));
                }
                if (sandwich.isToasted()) {
                    out.append(" - Toasted\n");
                }

                subtotal = subtotal.add(sandwich.getPriceTotal());
                counter++;
            }
        }
        if (labelPrinted) {
            out.append("\n");
        }

        // Chips
        counter = 1;
        labelPrinted = false;
        for (Product item : cart) {
            if (item instanceof Chips) {
                if (!labelPrinted) {
                    out.append("Chips:\n");
                    labelPrinted = true;
                }
                String price = "$" + String.format("%.2f", item.getPriceTotal());
                out.append("%2d) %-40s x %-2d| %6s%n".formatted(counter, item.getName(), item.getCartQuantity(), price));
                subtotal = subtotal.add(item.getPriceTotal().multiply(BigDecimal.valueOf(item.getCartQuantity())));
                counter++;
            }
        }
        if (labelPrinted) {
            out.append("\n");
        }

        // Drinks
        counter = 1;
        labelPrinted = false;
        for (Product item : cart) {
            if (item instanceof Drink drink) {
                if (!labelPrinted) {
                    out.append("Drinks:\n");
                    labelPrinted = true;
                }
                String label = drink.getContainerSize() + " " + drink.getName();
                String price = "$" + String.format("%.2f", drink.getPriceTotal());
                out.append("%2d) %-40s x %-2d| %6s%n".formatted(counter, label, drink.getCartQuantity(), price));
                subtotal = subtotal.add(drink.getPriceTotal().multiply(BigDecimal.valueOf(drink.getCartQuantity())));
                counter++;
            }
        }
        if (labelPrinted) {
            out.append("\n");
        }

        // Totals
        BigDecimal tax = subtotal.multiply(new BigDecimal("0.07"));
        BigDecimal total = subtotal.add(tax);

        out.append("-".repeat(57)).append("\n");
        out.append("Subtotal: $%.2f%n".formatted(subtotal));
        out.append("Tax:      $%.2f%n".formatted(tax));
        out.append("Total:    $%.2f%n".formatted(total));

        try (BufferedWriter receipt = new BufferedWriter(new FileWriter(fileName))) {
            receipt.write(out.toString());
        } catch (IOException e) {
            System.out.println(Console.ERROR("There was an error writing file."));
        }
    }

    private static String describe(Sandwich sandwich) {
        StringBuilder sb = new StringBuilder(sandwich.getBreadSize() + "\" " + sandwich.getBread().getName());

        ArrayList<Ingredients> parts = new ArrayList<>();
        parts.addAll(sandwich.getMeats());
        parts.addAll(sandwich.getCheeses());
        parts.addAll(sandwich.getToppings());
        parts.addAll(sandwich.getSauces());

        for (Ingredients part : parts) {
            sb.append(", ").append(part.getName());
        }
        if (sandwich.isExtraMeat()) {
            sb.append(", Extra Meat");
        }
        if (sandwich.isExtraCheese()) {
            sb.append(", Extra Cheese");
        }
        if (sandwich.isToasted()) {
            sb.append(", Toasted");
        }
        return sb.toString();
    }

    public static void saveFavorites(Sandwich sandwich, ArrayList<Sandwich> favorites) {
        StringBuilder line = new StringBuilder();
        line.append(sandwich.getBreadSize()).append("|")
                .append(sandwich.getBread().getName()).append("|");

        for (ArrayList<Ingredients> group : List.of(sandwich.getMeats(), sandwich.getCheeses(),
                sandwich.getToppings(), sandwich.getSauces())) {
            StringBuilder names = new StringBuilder();
            for (Ingredients ingredient : group) {
                if (!names.isEmpty()) {
                    names.append(",");
                }
                names.append(ingredient.getName());
            }
            line.append(names).append("|");
        }

        line.append(sandwich.isExtraMeat()).append("|")
                .append(sandwich.isExtraCheese()).append("|")
                .append(sandwich.isToasted()).append("|")
                .append("%.2f".formatted(sandwich.getPriceTotal()));

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("favorites.txt", true))) {
            writer.write(line.toString());
            writer.newLine();
            favorites.add(sandwich);
        } catch (IOException e) {
            System.out.println(Console.ERROR("Could not save favorite."));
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
                if (parts.length < 10) {
                    continue; // old or malformed line
                }

                Sandwich fav = new Sandwich();
                fav.setBreadSize(Integer.parseInt(parts[0].trim()));

                for (Ingredients bread : Ingredients.getBreads()) {
                    if (bread.getName().equals(parts[1].trim())) {
                        fav.setBread(bread);
                    }
                }
                if (fav.getBread() == null) {
                    continue;
                }

                List<ArrayList<Ingredients>> sources = List.of(Ingredients.getMeats(), Ingredients.getCheeses(),
                        Ingredients.getRegularToppings(), Ingredients.getSauces());
                List<ArrayList<Ingredients>> targets = List.of(fav.getMeats(), fav.getCheeses(),
                        fav.getToppings(), fav.getSauces());

                for (int i = 0; i < 4; i++) {
                    if (parts[i + 2].isBlank()) {
                        continue;
                    }
                    for (String name : parts[i + 2].split(",")) {
                        for (Ingredients ingredient : sources.get(i)) {
                            if (ingredient.getName().equals(name.trim())) {
                                targets.get(i).add(ingredient);
                            }
                        }
                    }
                }

                fav.setExtraMeat(Boolean.parseBoolean(parts[6].trim()));
                fav.setExtraCheese(Boolean.parseBoolean(parts[7].trim()));
                fav.setToasted(Boolean.parseBoolean(parts[8].trim()));

                favorites.add(fav);
            }
        } catch (IOException e) {
            // no favorites file yet — return empty list
        }
        return favorites;
    }
    public static ArrayList<Sandwich> loadSignatures() {
        ArrayList<Sandwich> signatures = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("signatures.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }

                String[] parts = line.split("\\|", -1);
                if (parts.length < 10) {
                    continue; // malformed line
                }

                Sandwich sig = new Sandwich();
                sig.setName(parts[0].trim());
                sig.setBreadSize(Integer.parseInt(parts[1].trim()));

                for (Ingredients bread : Ingredients.getBreads()) {
                    if (bread.getName().equals(parts[2].trim())) {
                        sig.setBread(bread);
                    }
                }
                if (sig.getBread() == null) {
                    continue; // unknown bread, skip line
                }

                List<ArrayList<Ingredients>> sources = List.of(Ingredients.getMeats(), Ingredients.getCheeses(),
                        Ingredients.getRegularToppings(), Ingredients.getSauces());
                List<ArrayList<Ingredients>> targets = List.of(sig.getMeats(), sig.getCheeses(),
                        sig.getToppings(), sig.getSauces());

                for (int g = 0; g < 4; g++) {
                    if (parts[g + 3].isBlank()) {
                        continue;
                    }
                    for (String name : parts[g + 3].split(",")) {
                        for (Ingredients ingredient : sources.get(g)) {
                            if (ingredient.getName().equals(name.trim())) {
                                targets.get(g).add(ingredient);
                            }
                        }
                    }
                }

                sig.setExtraMeat(Boolean.parseBoolean(parts[7].trim()));
                sig.setExtraCheese(Boolean.parseBoolean(parts[8].trim()));
                sig.setToasted(Boolean.parseBoolean(parts[9].trim()));

                signatures.add(sig);
            }
        } catch (IOException e) {
            System.out.println(Console.ERROR("Could not load signature menu."));
        }
        return signatures;
    }
}