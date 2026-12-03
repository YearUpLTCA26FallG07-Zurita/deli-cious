package com.pluralsight.StoreProduct;

import java.math.BigDecimal;
import java.util.ArrayList;

public abstract class Product {

    private static final String format = "%2d) %-43s (%3d cal.)       $%.2f";

    private int id;
    private String name;
    private int calories;
    private double servingSize;
    private BigDecimal priceTotal;
    private int cartQuantity;

    public static ArrayList<Product> ShoppingCart = new ArrayList<>();
    public static ArrayList<Product> DrinksHolder = new ArrayList<>();
    public static ArrayList<Product> SandwichHolder = new ArrayList<>();

    public Product() {}

    public Product(int id, String name, int calories, double servingSize, BigDecimal priceTotal) {
        this.id = id;
        this.name = name;
        this.calories = calories;
        this.servingSize = servingSize;
        this.priceTotal = priceTotal;
    }

    public int getId() {return id;}
    public void setId(int id) {this.id = id;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public int getCalories() {return calories;}
    public void setCalories(int calories) {this.calories = calories;}

    public double getServingSize() {return servingSize;}
    public void setServingSize(double servingSize) {this.servingSize = servingSize;}

    public BigDecimal getPriceTotal() {return priceTotal;}
    public void setPriceTotal(BigDecimal priceTotal) {this.priceTotal = priceTotal;}

    public int getCartQuantity() {return cartQuantity;}
    public void setCartQuantity(int cartQuantity) {this.cartQuantity = cartQuantity;}

    public ArrayList<Product> getShoppingCart() {return ShoppingCart;}



    public abstract Product pickProduct(Product item);

    public abstract void cancelOrder();

    @Override
    public String toString() {
        return format.formatted(id, name, calories, priceTotal);
    }
}