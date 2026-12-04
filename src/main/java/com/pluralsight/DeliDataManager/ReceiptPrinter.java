package com.pluralsight.DeliDataManager;

import com.pluralsight.StoreProduct.Product;
import com.pluralsight.StoreProduct.Sandwich;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class ReceiptPrinter {

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

    public static void saveReceipt(ArrayList<Product> cart) {
        String fileName = "receipts/" + LocalDateTime.now().format(FMT) + ".txt";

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

    // Lists only the slots that are filled in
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
}