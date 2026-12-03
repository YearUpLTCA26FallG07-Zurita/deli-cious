package com.pluralsight.StoreProduct;

import java.math.BigDecimal;
import java.util.ArrayList;

public abstract class Product {
    private String name;
    private BigDecimal priceTotal;
    private double servingSize;
    public static ArrayList<Product> ShoppingCart = new ArrayList<>();

    public Product(String name, BigDecimal priceTotal, double servingSize) {
        this.name = name;
        this.priceTotal = priceTotal;
        this.servingSize = servingSize;

    }
    public abstract Product newOrder();

    public ArrayList<Product> getShoppingCart() {return ShoppingCart;}
    public void setShoppingCart(ArrayList<Product> shoppingCart) {ShoppingCart = shoppingCart;}
}
