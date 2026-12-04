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

        try (BufferedWriter receipt = new BufferedWriter(new FileWriter(fileName))) {
            BigDecimal subtotal = BigDecimal.ZERO;

            for (Product item : cart) {
                if (item instanceof Sandwich sandwich) {
                    receipt.write(describe(sandwich) + "  $%.2f".formatted(sandwich.getPriceTotal()));
                    subtotal = subtotal.add(sandwich.getPriceTotal());
                } else {
                    BigDecimal lineTotal = item.getPriceTotal().multiply(BigDecimal.valueOf(item.getCartQuantity()));

                    if (item instanceof Drink drink) {
                        receipt.write("%dx %s %s  $%.2f".formatted(drink.getCartQuantity(),
                                drink.getContainerSize(), drink.getName(), lineTotal));
                    } else if (item instanceof Chips chips) {
                        receipt.write("%dx %s  $%.2f".formatted(chips.getCartQuantity(),
                                chips.getName(), lineTotal));
                    } else {
                        receipt.write(item.toString() + "  $%.2f".formatted(lineTotal));
                    }
                    subtotal = subtotal.add(lineTotal);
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