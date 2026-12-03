package com.pluralsight.DeliDataManager;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;

public class Ingredients {

    private static final ArrayList<Ingredients> breads = new ArrayList<>();
    private static final ArrayList<Ingredients> meats = new ArrayList<>();
    private static final ArrayList<Ingredients> cheeses = new ArrayList<>();
    private static final ArrayList<Ingredients> regularToppings = new ArrayList<>();
    private static final ArrayList<Ingredients> sauces = new ArrayList<>();

    public static final Ingredients WHITE_BREAD = new Ingredients(1, "White Bread", 135, true, false, BigDecimal.valueOf(5.50), BigDecimal.ZERO);
    public static final Ingredients WHEAT_BREAD = new Ingredients(2, "Wheat Bread", 125, true, false, BigDecimal.valueOf(5.50), BigDecimal.ZERO);
    public static final Ingredients RYE_BREAD   = new Ingredients(3, "Rye Bread", 120, true, false, BigDecimal.valueOf(5.50), BigDecimal.ZERO);
    public static final Ingredients WRAP        = new Ingredients(4, "Wrap", 105, true, false, BigDecimal.valueOf(5.50), BigDecimal.ZERO);

    public static final Ingredients STEAK      = new Ingredients(1, "Steak", 190, false, false, BigDecimal.valueOf(1.00), BigDecimal.valueOf(0.50));
    public static final Ingredients HAM        = new Ingredients(2, "Ham", 90, false, false, BigDecimal.valueOf(1.00), BigDecimal.valueOf(0.50));
    public static final Ingredients SALAMI     = new Ingredients(3, "Salami", 210, false, false, BigDecimal.valueOf(1.00), BigDecimal.valueOf(0.50));
    public static final Ingredients ROAST_BEEF = new Ingredients(4, "Roast Beef", 120, false, false, BigDecimal.valueOf(1.00), BigDecimal.valueOf(0.50));
    public static final Ingredients CHICKEN    = new Ingredients(5, "Chicken", 110, false, false, BigDecimal.valueOf(1.00), BigDecimal.valueOf(0.50));
    public static final Ingredients BACON      = new Ingredients(6, "Bacon", 130, false, false, BigDecimal.valueOf(1.00), BigDecimal.valueOf(0.50));

    public static final Ingredients AMERICAN  = new Ingredients(1, "American", 140, false, true, BigDecimal.valueOf(0.75), BigDecimal.valueOf(0.30));
    public static final Ingredients PROVOLONE = new Ingredients(2, "Provolone", 160, false, true, BigDecimal.valueOf(0.75), BigDecimal.valueOf(0.30));
    public static final Ingredients CHEDDAR   = new Ingredients(3, "Cheddar", 180, false, true, BigDecimal.valueOf(0.75), BigDecimal.valueOf(0.30));
    public static final Ingredients SWISS     = new Ingredients(4, "Swiss", 160, false, true, BigDecimal.valueOf(0.75), BigDecimal.valueOf(0.30));

    public static final Ingredients LETTUCE   = new Ingredients(1, "Lettuce", 4, false, false, BigDecimal.ZERO, BigDecimal.ZERO);
    public static final Ingredients PEPPERS   = new Ingredients(2, "Peppers", 8, false, false, BigDecimal.ZERO, BigDecimal.ZERO);
    public static final Ingredients ONIONS    = new Ingredients(3, "Onions", 16, false, false, BigDecimal.ZERO, BigDecimal.ZERO);
    public static final Ingredients TOMATOES  = new Ingredients(4, "Tomatoes", 10, false, false, BigDecimal.ZERO, BigDecimal.ZERO);
    public static final Ingredients JALAPENOS = new Ingredients(5, "Jalapeños", 3, false, false, BigDecimal.ZERO, BigDecimal.ZERO);
    public static final Ingredients CUCUMBERS = new Ingredients(6, "Cucumbers", 5, false, false, BigDecimal.ZERO, BigDecimal.ZERO);
    public static final Ingredients PICKLES   = new Ingredients(7, "Pickles", 4, false, false, BigDecimal.ZERO, BigDecimal.ZERO);
    public static final Ingredients GUACAMOLE = new Ingredients(8, "Guacamole", 50, false, false, BigDecimal.ZERO, BigDecimal.ZERO);
    public static final Ingredients MUSHROOMS = new Ingredients(9, "Mushrooms", 5, false, false, BigDecimal.ZERO, BigDecimal.ZERO);

    public static final Ingredients MAYO            = new Ingredients(1, "Mayo", 90, false, false, BigDecimal.ZERO, BigDecimal.ZERO);
    public static final Ingredients MUSTARD         = new Ingredients(2, "Mustard", 3, false, false, BigDecimal.ZERO, BigDecimal.ZERO);
    public static final Ingredients KETCHUP         = new Ingredients(3, "Ketchup", 15, false, false, BigDecimal.ZERO, BigDecimal.ZERO);
    public static final Ingredients ITALIAN         = new Ingredients(4, "Italian", 40, false, false, BigDecimal.ZERO, BigDecimal.ZERO);
    public static final Ingredients THOUSAND_ISLAND = new Ingredients(5, "Thousand Island", 60, false, false, BigDecimal.ZERO, BigDecimal.ZERO);
    public static final Ingredients VINAIGRETTE     = new Ingredients(6, "Vinaigrette", 45, false, false, BigDecimal.ZERO, BigDecimal.ZERO);

    static {
        breads.addAll(Arrays.asList(WHITE_BREAD, WHEAT_BREAD, RYE_BREAD, WRAP));
        meats.addAll(Arrays.asList(STEAK, HAM, SALAMI, ROAST_BEEF, CHICKEN, BACON));
        cheeses.addAll(Arrays.asList(AMERICAN, PROVOLONE, CHEDDAR, SWISS));
        regularToppings.addAll(Arrays.asList(LETTUCE, PEPPERS, ONIONS, TOMATOES, JALAPENOS, CUCUMBERS, PICKLES, GUACAMOLE, MUSHROOMS));
        sauces.addAll(Arrays.asList(MAYO, MUSTARD, KETCHUP, ITALIAN, THOUSAND_ISLAND, VINAIGRETTE));
    }

    // ---------- FIELDS ----------
    private int id;
    private String name;
    private int calories;
    private BigDecimal price;
    private BigDecimal priceExtra;
    private boolean isGlutenFree;
    private boolean isDairyFree;
    private boolean wantsExtra;

    // ---------- CONSTRUCTORS ----------
    public Ingredients(int id, String name, int calories, boolean isGlutenFree, boolean isDairyFree, BigDecimal price, BigDecimal priceExtra) {
        this(id, name, calories, isGlutenFree, isDairyFree, price, priceExtra, false);
    }

    public Ingredients(int id, String name, int calories, boolean isGlutenFree, boolean isDairyFree, BigDecimal price, BigDecimal priceExtra, boolean wantsExtra) {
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
    }

    // ---------- STATIC LIST GETTERS ----------
    public static ArrayList<Ingredients> getBreads() { return breads; }
    public static ArrayList<Ingredients> getMeats() { return meats; }
    public static ArrayList<Ingredients> getCheeses() { return cheeses; }
    public static ArrayList<Ingredients> getRegularToppings() { return regularToppings; }
    public static ArrayList<Ingredients> getSauces() { return sauces; }

    // ---------- GETTERS / SETTERS ----------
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

    public boolean isGlutenFree() { return isGlutenFree; }
    public boolean isDairyFree() { return isDairyFree; }

    public boolean wantsExtra() { return wantsExtra; }
    public void setWantsExtra(boolean wantsExtra) { this.wantsExtra = wantsExtra; }

    // ---------- SIZE PRICING ----------
    public static void increasePriceBySize(int option) {
        // same logic as before, but no longer repeated inside a loop over breads
        // see warning below
    }

    @Override
    public String toString() {
        return "%d) %-30s (%3d cal.)       $%.2f".formatted(id, name, calories, price);
    }
}