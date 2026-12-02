package com.pluralsight.DeliDataManager;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;

public class Ingredients {
    private final ArrayList<Ingredients> breads = new ArrayList<>();
    private final ArrayList<Ingredients> meats = new ArrayList<>();
    private final ArrayList<Ingredients> cheeses = new ArrayList<>();
    private final ArrayList<Ingredients> regularToppings = new ArrayList<>();
    private final ArrayList<Ingredients> sauces = new ArrayList<>();

    private int id;
    private String name;
    private int calories;
    private BigDecimal price;
    private BigDecimal priceExtra;
    private boolean isGlutenFree;
    private boolean isDairyFree;
    private boolean wantsExtra;

    public Ingredients(int id, String name, int calories, boolean isGlutenFree, boolean isDairyFree, BigDecimal price, BigDecimal priceExtra) {
        this.id = id;
        this.name = name;
        this.calories = calories;
        this.isGlutenFree = isGlutenFree;
        this.isDairyFree = isDairyFree;
        this.price = price;
        this.priceExtra = priceExtra;
    }
    public Ingredients(int id, String name, int calories, boolean isGlutenFree, boolean isDairyFree, BigDecimal price, BigDecimal priceExtra,
                       boolean wantsExtra) {
        this.id = id;
        this.name = name;
        this.calories = calories;
        this.isGlutenFree = isGlutenFree;
        this.isDairyFree = isDairyFree;
        this.price = price;
        this.priceExtra = priceExtra;
        this.wantsExtra = wantsExtra;
    }


    public Ingredients() {

        breads.addAll(Arrays.asList(
                new Ingredients(1, "White Bread", 135, true, false, BigDecimal.valueOf(5.50), BigDecimal.ZERO),
                new Ingredients(2, "Wheat Bread", 125, true, false, BigDecimal.valueOf(5.50), BigDecimal.ZERO),
                new Ingredients(3, "Rye Bread", 120, true, false, BigDecimal.valueOf(5.50), BigDecimal.ZERO),
                new Ingredients(4, "Wrap", 105, true, false, BigDecimal.valueOf(5.50), BigDecimal.ZERO)));

        meats.addAll(Arrays.asList(
                new Ingredients(1, "Steak", 190, false, false, BigDecimal.valueOf(1.00), BigDecimal.valueOf(0.50), false),
                new Ingredients(2, "Ham", 90, false, false, BigDecimal.valueOf(1.00), BigDecimal.valueOf(0.50), false),
                new Ingredients(3, "Salami", 210, false, false, BigDecimal.valueOf(1.00), BigDecimal.valueOf(0.50), false),
                new Ingredients(4, "Roast Beef", 120, false, false, BigDecimal.valueOf(1.00), BigDecimal.valueOf(0.50), false),
                new Ingredients(5, "Chicken", 110, false, false, BigDecimal.valueOf(1.00), BigDecimal.valueOf(0.50), false),
                new Ingredients(6, "Bacon", 130, false, false, BigDecimal.valueOf(1.00), BigDecimal.valueOf(0.50), false)));

        cheeses.addAll(Arrays.asList(
                new Ingredients(1, "American", 140, false, true, BigDecimal.valueOf(0.75), BigDecimal.valueOf(0.30), false),
                new Ingredients(2, "Provolone", 160, false, true, BigDecimal.valueOf(0.75), BigDecimal.valueOf(0.30), false),
                new Ingredients(3, "Cheddar", 180, false, true, BigDecimal.valueOf(0.75), BigDecimal.valueOf(0.30), false),
                new Ingredients(4, "Swiss", 160, false, true, BigDecimal.valueOf(0.75), BigDecimal.valueOf(0.30), false)));

        regularToppings.addAll(Arrays.asList(
                new Ingredients(1, "Lettuce", 4, false, false, BigDecimal.valueOf(0.00), BigDecimal.ZERO, false),
                new Ingredients(2, "Peppers", 8, false, false, BigDecimal.valueOf(0.00), BigDecimal.ZERO, false),
                new Ingredients(3, "Onions", 16, false, false, BigDecimal.valueOf(0.00), BigDecimal.ZERO, false),
                new Ingredients(4, "Tomatoes", 10, false, false, BigDecimal.valueOf(0.00), BigDecimal.ZERO, false),
                new Ingredients(5, "Jalapeños", 3, false, false, BigDecimal.valueOf(0.00), BigDecimal.ZERO, false),
                new Ingredients(6, "Cucumbers", 5, false, false, BigDecimal.valueOf(0.00), BigDecimal.ZERO, false),
                new Ingredients(7, "Pickles", 4, false, false, BigDecimal.valueOf(0.00), BigDecimal.ZERO, false),
                new Ingredients(8, "Guacamole", 50, false, false, BigDecimal.valueOf(0.00), BigDecimal.ZERO, false),
                new Ingredients(9, "Mushrooms", 5, false, false, BigDecimal.valueOf(0.00), BigDecimal.ZERO, false)));

        sauces.addAll(Arrays.asList(
                new Ingredients(1, "Mayo", 90, false, false, BigDecimal.valueOf(0.00), BigDecimal.ZERO),
                new Ingredients(2, "Mustard", 3, false, false, BigDecimal.valueOf(0.00), BigDecimal.ZERO),
                new Ingredients(3, "Ketchup", 15, false, false, BigDecimal.valueOf(0.00), BigDecimal.ZERO),
                new Ingredients(4, "Italian", 40, false, false, BigDecimal.valueOf(0.00), BigDecimal.ZERO),
                new Ingredients(5, "Thousand Island", 60, false, false, BigDecimal.valueOf(0.00), BigDecimal.ZERO),
                new Ingredients(6, "Vinaigrette", 45, false, false, BigDecimal.valueOf(0.00), BigDecimal.ZERO)));
    }

    public ArrayList<Ingredients> getBreads() { return breads; }
    public ArrayList<Ingredients> getMeats() { return meats; }
    public ArrayList<Ingredients> getCheeses() { return cheeses; }
    public ArrayList<Ingredients> getRegularToppings() { return regularToppings; }
    public ArrayList<Ingredients> getSauces() { return sauces; }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getCalories() { return calories; }
    public void setCalories(int calories) { this.calories = calories; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public BigDecimal getPriceExtra() { return priceExtra; }
    public void setPriceExtra(BigDecimal priceExtra) { this.priceExtra = priceExtra; }

    public boolean isWantsExtra() {return wantsExtra;}
    public void setWantsExtra(boolean wantsExtra) {this.wantsExtra = wantsExtra;}

    public void increasePriceBySize(int option) {
        for (Ingredients bread : breads) {
            switch (option) {
                case 2 -> { //Medium Sandwich size
                    bread.setPrice(BigDecimal.valueOf(7.00));
                    bread.setCalories(bread.getCalories() * 2);
                    for (Ingredients meat : meats) {
                        meat.setPrice(BigDecimal.valueOf(2.00));
                        meat.setPriceExtra(BigDecimal.valueOf(1.00));
                    }
                    for (Ingredients cheese : cheeses) {
                        cheese.setPrice(BigDecimal.valueOf(1.50));
                        cheese.setPriceExtra(BigDecimal.valueOf(0.60));
                    }
                }
                case 3 -> { //Large Sandwich size
                    bread.setPrice(BigDecimal.valueOf(8.50));
                    bread.setCalories(bread.getCalories() * 3);
                    for (Ingredients meat : meats) {
                        meat.setPrice(BigDecimal.valueOf(3.00));
                        meat.setPriceExtra(BigDecimal.valueOf(1.50));
                    }
                    for (Ingredients cheese : cheeses) {
                        cheese.setPrice(BigDecimal.valueOf(2.25));
                        cheese.setPriceExtra(BigDecimal.valueOf(0.90));
                    }
                }
            }
        }
    }

    @Override
    public String toString() {
        return "%d) %-30s (%3d cal.)       $%.2f".formatted(id, name, calories, price);
    }
    public String toString(boolean wantsExtra) {
        String format = null;
        if (wantsExtra){
            format = "%d) EXTRA %-30s ($%.2f)".formatted(id, name.toUpperCase(), priceExtra);
        } else {
            "%d) %-30s (%3d cal.)       $%.2f".formatted(id, name, calories, price);
        }
        return format;
    }
}