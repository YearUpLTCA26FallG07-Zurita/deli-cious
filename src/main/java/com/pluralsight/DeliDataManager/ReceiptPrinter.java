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
            BigDecimal total = BigDecimal.ZERO;

            for (Product item : cart) {
                if (item instanceof Sandwich sandwich) {
                    receipt.write(describe(sandwich) + "  $" + sandwich.getPriceTotal());
                } else {
                    receipt.write(item.toString());
                }
                receipt.newLine();
                total = total.add(item.getPriceTotal());
            }

            receipt.newLine();
            receipt.write("TOTAL: $%.2f".formatted(total));
            receipt.newLine();

        } catch (IOException e) {
            System.out.println("There was an error writing file.");
        }
    }

    // Lists only the slots that are filled in
    private static String describe(Sandwich s) {
        StringBuilder sb = new StringBuilder(s.getBreadSize() + "\" " + s.getBreadType().getName());

        Ingredients[] parts = {
                s.getToppingMeat1(), s.getToppingMeat2(),
                s.getToppingCheese1(), s.getToppingCheese2(),
                s.getToppingRegular1(), s.getToppingRegular2(), s.getToppingRegular3(),
                s.getSauce1(), s.getSauce2()
        };
        for (Ingredients part : parts) {
            if (part != null) {
                sb.append(", ").append(part.getName());
            }
        }
        if (s.isToasted()) {
            sb.append(", Toasted");
        }
        return sb.toString();
    }
    public void completePurchase() {

    }
}