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

    private String name;
    private int calories;
    private boolean isGlutenFree;
    private boolean isDairyFree;
    private BigDecimal price;

    public Ingredients(String name, int calories, boolean isGlutenFree, boolean isDairyFree, BigDecimal price) {
        this.name = name;
        this.calories = calories;
        this.isGlutenFree = isGlutenFree;
        this.isDairyFree = isDairyFree;
        this.price = price;
    }

    public Ingredients() {

        breads.addAll(Arrays.asList(
                new Ingredients("White Bread",      135, true,  false, BigDecimal.valueOf(5.50)),
                new Ingredients("Wheat Bread",      125, true,  false, BigDecimal.valueOf(5.50)),
                new Ingredients("Rye Bread",        120, true,  false, BigDecimal.valueOf(5.50)),
                new Ingredients("Wrap",             105, true,  false, BigDecimal.valueOf(5.50))));
        meats.addAll(Arrays.asList(
                new Ingredients("Steak",            190, false, false, BigDecimal.valueOf(1.00)),
                new Ingredients("Ham",              90,  false, false, BigDecimal.valueOf(1.00)),
                new Ingredients("Salami",           210, false, false, BigDecimal.valueOf(1.00)),
                new Ingredients("Roast Beef",       120, false, false, BigDecimal.valueOf(1.00)),
                new Ingredients("Chicken",          110, false, false, BigDecimal.valueOf(1.00)),
                new Ingredients("Bacon",            130, false, false, BigDecimal.valueOf(1.00))));
        cheeses.addAll(Arrays.asList(
                new Ingredients("American",         140, false,  true, BigDecimal.valueOf(0.75)),
                new Ingredients("Provolone",        160, false,  true, BigDecimal.valueOf(0.75)),
                new Ingredients("Cheddar",          180, false,  true, BigDecimal.valueOf(0.75)),
                new Ingredients("Swiss",            160, false,  true, BigDecimal.valueOf(0.75))));
        regularToppings.addAll(Arrays.asList(
                new Ingredients("Lettuce",          4,   false, false, BigDecimal.valueOf(0.00)),
                new Ingredients("Peppers",          8,   false, false, BigDecimal.valueOf(0.00)),
                new Ingredients("Onions",           16,  false, false, BigDecimal.valueOf(0.00)),
                new Ingredients("Tomatoes",         10,  false, false, BigDecimal.valueOf(0.00)),
                new Ingredients("Jalapeños",        3,   false, false, BigDecimal.valueOf(0.00)),
                new Ingredients("Cucumbers",        5,   false, false, BigDecimal.valueOf(0.00)),
                new Ingredients("Pickles",          4,   false, false, BigDecimal.valueOf(0.00)),
                new Ingredients("Guacamole",        50,  false, false, BigDecimal.valueOf(0.00)),
                new Ingredients("Mushrooms",        5,   false, false, BigDecimal.valueOf(0.00))));
        sauces.addAll(Arrays.asList(
                new Ingredients("Mayo",             90,  false, false, BigDecimal.valueOf(0.00)),
                new Ingredients("Mustard",          3,   false, false, BigDecimal.valueOf(0.00)),
                new Ingredients("Ketchup",          15,  false, false, BigDecimal.valueOf(0.00)),
                new Ingredients("Italian",          40,  false, false, BigDecimal.valueOf(0.00)),
                new Ingredients("Thousand Island",  60,  false, false, BigDecimal.valueOf(0.00)),
                new Ingredients("Vinaigrette",      45,  false, false, BigDecimal.valueOf(0.00))));
    }

    public ArrayList<Ingredients> getBreads() {return breads;}
    public ArrayList<Ingredients> getMeats() {return meats;}
    public ArrayList<Ingredients> getCheeses() {return cheeses;}
    public ArrayList<Ingredients> getRegularToppings() {return regularToppings;}
    public ArrayList<Ingredients> getSauces() {return sauces;}

    public String getName() {return name;}

    public int getCalories() {return calories;}
    public void setCalories(int calories) {this.calories = calories;}

    public BigDecimal getPrice() {return price;}
    public void setPrice(BigDecimal price) {this.price = price;}

    @Override
    public String toString() {
        return "%-30s (%3d cal.)       $%.2f".formatted(name, calories, price);
    }
}