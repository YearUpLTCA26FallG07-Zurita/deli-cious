package com.pluralsight.DeliDataManager;

import com.pluralsight.StoreProduct.Product;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;

public class Ingredients extends Product {

    private static final ArrayList<Ingredients> breads = new ArrayList<>();
    private static final ArrayList<Ingredients> meats = new ArrayList<>();
    private static final ArrayList<Ingredients> cheeses = new ArrayList<>();
    private static final ArrayList<Ingredients> regularToppings = new ArrayList<>();
    private static final ArrayList<Ingredients> sauces = new ArrayList<>();

    // Constructor order: id, name, calories, servingSize, price, priceExtra, containsGluten, containsDairy
    public static final Ingredients WHITE_BREAD = new Ingredients(1, "White Bread", 135, 1.0, BigDecimal.valueOf(5.50), BigDecimal.ZERO, true, false);
    public static final Ingredients WHEAT_BREAD = new Ingredients(2, "Wheat Bread", 125, 1.0, BigDecimal.valueOf(5.50), BigDecimal.ZERO, true, false);
    public static final Ingredients RYE_BREAD   = new Ingredients(3, "Rye Bread",   120, 1.0, BigDecimal.valueOf(5.50), BigDecimal.ZERO, true, false);
    public static final Ingredients WRAP        = new Ingredients(4, "Wrap",        105, 1.0, BigDecimal.valueOf(5.50), BigDecimal.ZERO, true, false);

    public static final Ingredients STEAK      = new Ingredients(1, "Steak",      190, 1.0, BigDecimal.valueOf(1.00), BigDecimal.valueOf(0.50), false, false);
    public static final Ingredients HAM        = new Ingredients(2, "Ham",         90, 1.0, BigDecimal.valueOf(1.00), BigDecimal.valueOf(0.50), false, false);
    public static final Ingredients SALAMI     = new Ingredients(3, "Salami",     210, 1.0, BigDecimal.valueOf(1.00), BigDecimal.valueOf(0.50), false, false);
    public static final Ingredients ROAST_BEEF = new Ingredients(4, "Roast Beef", 120, 1.0, BigDecimal.valueOf(1.00), BigDecimal.valueOf(0.50), false, false);
    public static final Ingredients CHICKEN    = new Ingredients(5, "Chicken",    110, 1.0, BigDecimal.valueOf(1.00), BigDecimal.valueOf(0.50), false, false);
    public static final Ingredients BACON      = new Ingredients(6, "Bacon",      130, 1.0, BigDecimal.valueOf(1.00), BigDecimal.valueOf(0.50), false, false);

    public static final Ingredients AMERICAN  = new Ingredients(1, "American",  140, 1.0, BigDecimal.valueOf(0.75), BigDecimal.valueOf(0.30), false, true);
    public static final Ingredients PROVOLONE = new Ingredients(2, "Provolone", 160, 1.0, BigDecimal.valueOf(0.75), BigDecimal.valueOf(0.30), false, true);
    public static final Ingredients CHEDDAR   = new Ingredients(3, "Cheddar",   180, 1.0, BigDecimal.valueOf(0.75), BigDecimal.valueOf(0.30), false, true);
    public static final Ingredients SWISS     = new Ingredients(4, "Swiss",     160, 1.0, BigDecimal.valueOf(0.75), BigDecimal.valueOf(0.30), false, true);

    public static final Ingredients LETTUCE   = new Ingredients(1, "Lettuce",    4, 1.0, BigDecimal.ZERO, BigDecimal.ZERO, false, false);
    public static final Ingredients PEPPERS   = new Ingredients(2, "Peppers",    8, 1.0, BigDecimal.ZERO, BigDecimal.ZERO, false, false);
    public static final Ingredients ONIONS    = new Ingredients(3, "Onions",     16, 1.0, BigDecimal.ZERO, BigDecimal.ZERO, false, false);
    public static final Ingredients TOMATOES  = new Ingredients(4, "Tomatoes",   10, 1.0, BigDecimal.ZERO, BigDecimal.ZERO, false, false);
    public static final Ingredients JALAPENOS = new Ingredients(5, "Jalapeños",   3, 1.0, BigDecimal.ZERO, BigDecimal.ZERO, false, false);
    public static final Ingredients CUCUMBERS = new Ingredients(6, "Cucumbers",   5, 1.0, BigDecimal.ZERO, BigDecimal.ZERO, false, false);
    public static final Ingredients PICKLES   = new Ingredients(7, "Pickles",     4, 1.0, BigDecimal.ZERO, BigDecimal.ZERO, false, false);
    public static final Ingredients GUACAMOLE = new Ingredients(8, "Guacamole",  50, 1.0, BigDecimal.ZERO, BigDecimal.ZERO, false, false);
    public static final Ingredients MUSHROOMS = new Ingredients(9, "Mushrooms",   5, 1.0, BigDecimal.ZERO, BigDecimal.ZERO, false, false);

    public static final Ingredients MAYO            = new Ingredients(1, "Mayo",            90, 1.0, BigDecimal.ZERO, BigDecimal.ZERO, false, false);
    public static final Ingredients MUSTARD         = new Ingredients(2, "Mustard",          3, 1.0, BigDecimal.ZERO, BigDecimal.ZERO, false, false);
    public static final Ingredients KETCHUP         = new Ingredients(3, "Ketchup",         15, 1.0, BigDecimal.ZERO, BigDecimal.ZERO, false, false);
    public static final Ingredients ITALIAN         = new Ingredients(4, "Italian",         40, 1.0, BigDecimal.ZERO, BigDecimal.ZERO, false, false);
    public static final Ingredients THOUSAND_ISLAND = new Ingredients(5, "Thousand Island", 60, 1.0, BigDecimal.ZERO, BigDecimal.ZERO, false, false);
    public static final Ingredients VINAIGRETTE     = new Ingredients(6, "Vinaigrette",     45, 1.0, BigDecimal.ZERO, BigDecimal.ZERO, false, false);

    static {
        breads.addAll(Arrays.asList(WHITE_BREAD, WHEAT_BREAD, RYE_BREAD, WRAP));
        meats.addAll(Arrays.asList(STEAK, HAM, SALAMI, ROAST_BEEF, CHICKEN, BACON));
        cheeses.addAll(Arrays.asList(AMERICAN, PROVOLONE, CHEDDAR, SWISS));
        regularToppings.addAll(Arrays.asList(LETTUCE, PEPPERS, ONIONS, TOMATOES, JALAPENOS, CUCUMBERS, PICKLES, GUACAMOLE, MUSHROOMS));
        sauces.addAll(Arrays.asList(MAYO, MUSTARD, KETCHUP, ITALIAN, THOUSAND_ISLAND, VINAIGRETTE));
    }

    private BigDecimal priceExtra;
    private boolean containsGluten;
    private boolean containsDairy;
    private boolean wantsExtra;

    public Ingredients() {
        super();
    }

    public Ingredients(int id, String name, int calories, double servingSize, BigDecimal price,
                       BigDecimal priceExtra, boolean containsGluten, boolean containsDairy) {
        this(id, name, calories, servingSize, price, priceExtra, containsGluten, containsDairy, false);
    }

    public Ingredients(int id, String name, int calories, double servingSize, BigDecimal price,
                       BigDecimal priceExtra, boolean containsGluten, boolean containsDairy, boolean wantsExtra) {
        super(id, name, calories, servingSize, price);
        this.priceExtra     = priceExtra;
        this.containsGluten = containsGluten;
        this.containsDairy  = containsDairy;
        this.wantsExtra     = wantsExtra;
    }

    public Ingredients(Ingredients other) {
        this(other.getId(), other.getName(), other.getCalories(), other.getServingSize(),
                other.getPriceTotal(), other.priceExtra, other.containsGluten, other.containsDairy,
                other.wantsExtra);
    }

    public static ArrayList<Ingredients> getBreads() { return breads; }
    public static ArrayList<Ingredients> getMeats() { return meats; }
    public static ArrayList<Ingredients> getCheeses() { return cheeses; }
    public static ArrayList<Ingredients> getRegularToppings() { return regularToppings; }
    public static ArrayList<Ingredients> getSauces() { return sauces; }

    public BigDecimal getPrice() { return getPriceTotal(); }
    public void setPrice(BigDecimal price) { setPriceTotal(price); }

    public BigDecimal getPriceExtra() { return priceExtra; }
    public void setPriceExtra(BigDecimal priceExtra) { this.priceExtra = priceExtra; }

    public boolean isContainsGluten() { return containsGluten; }
    public void setContainsGluten(boolean containsGluten) { this.containsGluten = containsGluten; }

    public boolean isContainsDairy() { return containsDairy; }
    public void setContainsDairy(boolean containsDairy) { this.containsDairy = containsDairy; }

    public boolean wantsExtra() { return wantsExtra; }
    public void setWantsExtra(boolean wantsExtra) { this.wantsExtra = wantsExtra; }

    public Ingredients asExtra() {
        Ingredients extra = new Ingredients(this);
        extra.setName("EXTRA " + getName());
        extra.setPriceTotal(priceExtra);
        extra.setWantsExtra(true);
        return extra;
    }

    public static BigDecimal getPriceForSize(Ingredients ingredient, int size) {
        if (breads.contains(ingredient)) {
            // 5.50, 7.00, 8.50
            return ingredient.getPriceTotal()
                    .add(BigDecimal.valueOf(1.50).multiply(BigDecimal.valueOf(size - 1)));
        }
        return ingredient.getPriceTotal().multiply(BigDecimal.valueOf(size));
    }

    public static BigDecimal getExtraPriceForSize(Ingredients ingredient, int size) {
        return ingredient.getPriceExtra().multiply(BigDecimal.valueOf(size));
    }

    @Override
    public Product addToOrder(Product item, int option){
        return null;
    }

    @Override
    public void cancelOrder() {

    }
}
