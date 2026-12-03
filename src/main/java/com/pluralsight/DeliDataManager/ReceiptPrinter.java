package com.pluralsight.DeliDataManager;
import com.pluralsight.StoreProduct.Product;
import com.pluralsight.StoreProduct.Sandwich;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class ReceiptPrinter {
    static String fileName = String.valueOf(LocalDateTime.now());
    public static void saveReceipt(ArrayList<Product> ShoppingCart) {

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        String fileName = "C:\\Users\\zurit\\pluralsight\\capstones\\deli-cious-bodega\\src\\main\\receipts\\" + LocalDateTime.now().format(fmt) + ".txt";

        try (BufferedWriter receipt = new BufferedWriter(new FileWriter(fileName))) {
            for (Product item : Product.ShoppingCart){
                if (item instanceof Sandwich) {
                    receipt.write(((Sandwich) item).getBreadSize() + "|" +
                                      ((Sandwich) item).getBreadType().getName() + "|" +
                                      ((Sandwich) item).getToppingMeat1().getName() + "|" +
                                      ((Sandwich) item).getToppingMeat2().getName() + "|" +
                                      ((Sandwich) item).getToppingCheese1().getName() + "|" +
                                      ((Sandwich) item).getToppingCheese2().getName() + "|" +
                                      ((Sandwich) item).getToppingRegular1().getName() + "|" +
                                      ((Sandwich) item).getToppingRegular2().getName() + "|" +
                                      ((Sandwich) item).getToppingRegular3().getName() + "|" +
                                      ((Sandwich) item).getSauce1().getName() + "|" +
                                      ((Sandwich) item).getSauce2().getName() + "|" +
                                      ((Sandwich) item).isToasted() + "|" +
                                      ((Sandwich) item).getSandwichPrice());
                }
            }
            receipt.newLine();
        } catch (IOException e) {
            System.out.println("There was an error writing file.");;
        } ;
    }
}
