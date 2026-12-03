package com.pluralsight.StoreProduct;

import com.pluralsight.UserInterface.TextColors;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;

public class Chips extends Product {

    private static final ArrayList<Chips> chipsInventory = new ArrayList<>();
    public static ArrayList<Chips> ChipsHolder = new ArrayList<>();

    public static final Chips LAYS_CLASSIC                = new Chips( 1, "Lay's Classic",                             160, 1.0, new BigDecimal("1.50"), false, false, 0);
    public static final Chips KETTLE_SALT_VINEGAR         = new Chips( 2, "Kettle Brand Salt & Vinegar",               150, 1.0, new BigDecimal("1.50"), false, false, 0);
    public static final Chips TOSTITOS_ORIGINAL           = new Chips( 3, "Tostitos Original",                         140, 1.0, new BigDecimal("1.50"), false, false, 0);
    public static final Chips TERRA_SWEET_POTATO          = new Chips( 4, "Terra Sweet Potato",                        150, 1.0, new BigDecimal("1.50"), false, false, 0);
    public static final Chips KETTLE_JALAPENO             = new Chips( 5, "Kettle Brand Jalapeño",                     150, 1.0, new BigDecimal("1.50"), false, false, 0);
    public static final Chips SENSIBLE_VEGGIE_STRAWS      = new Chips( 6, "Sensible Portions Garden Veggie Straws",    130, 1.0, new BigDecimal("1.50"), false, false, 0);
    public static final Chips LAYS_BARBECUE               = new Chips( 7, "Lay's Barbecue",                            150, 1.0, new BigDecimal("1.50"), false, true,  0);
    public static final Chips LAYS_SOUR_CREAM_ONION       = new Chips( 8, "Lay's Sour Cream & Onion",                  160, 1.0, new BigDecimal("1.50"), false, true,  0);
    public static final Chips LATE_JULY_NACHO_CHIPOTLE    = new Chips( 9, "Late July Nacho Chipotle",                  140, 1.0, new BigDecimal("1.50"), false, true,  0);
    public static final Chips RUFFLES_CHEDDAR_SOUR_CREAM  = new Chips(10, "Ruffles Cheddar & Sour Cream",              160, 1.0, new BigDecimal("1.50"), false, true,  0);
    public static final Chips STACYS_SIMPLY_NAKED_PITA    = new Chips(11, "Stacy's Simply Naked Pita Chips",           130, 1.0, new BigDecimal("1.50"), true,  false, 0);
    public static final Chips SNYDERS_PRETZEL_CHIPS       = new Chips(12, "Snyder's of Hanover Pretzel Chips",         110, 1.0, new BigDecimal("1.50"), true,  false, 0);
    public static final Chips SUN_CHIPS_ORIGINAL          = new Chips(13, "Sun Chips Original",                        140, 1.0, new BigDecimal("1.50"), true,  false, 0);
    public static final Chips STACYS_PARMESAN_GARLIC_PITA = new Chips(14, "Stacy's Parmesan Garlic & Herb Pita Chips", 130, 1.0, new BigDecimal("1.50"), true,  true,  0);
    public static final Chips SUN_CHIPS_RANCH             = new Chips(15, "Sun Chips Ranch",                           140, 1.0, new BigDecimal("1.50"), true,  true,  0);

    static {
        chipsInventory.addAll(Arrays.asList(
                LAYS_CLASSIC, KETTLE_SALT_VINEGAR, TOSTITOS_ORIGINAL, TERRA_SWEET_POTATO,
                KETTLE_JALAPENO, SENSIBLE_VEGGIE_STRAWS, LAYS_BARBECUE, LAYS_SOUR_CREAM_ONION,
                LATE_JULY_NACHO_CHIPOTLE, RUFFLES_CHEDDAR_SOUR_CREAM, STACYS_SIMPLY_NAKED_PITA,
                SNYDERS_PRETZEL_CHIPS, SUN_CHIPS_ORIGINAL, STACYS_PARMESAN_GARLIC_PITA, SUN_CHIPS_RANCH));
    }

    private boolean containsGluten;
    private boolean containsDairy;
    private int     cartQuantity;

    public Chips() {
        super(0, "Chips", 0, 0.0, BigDecimal.ZERO);
        this.containsGluten = false;
        this.containsDairy  = false;
    }

    public Chips(int id, String name, int calories, double servingSize, BigDecimal priceTotal,
                 boolean containsGluten, boolean containsDairy, int cartQuantity) {
        super(id, name, calories, servingSize, priceTotal);
        this.containsGluten = containsGluten;
        this.containsDairy  = containsDairy;
        this.cartQuantity   = cartQuantity;
    }

    public static ArrayList<Chips> getChipsInventory() {return chipsInventory;}

    public boolean isContainsGluten() {return containsGluten;}
    public void setContainsGluten(boolean containsGluten) {this.containsGluten = containsGluten;}

    public boolean isContainsDairy() {return containsDairy;}
    public void setContainsDairy(boolean containsDairy) {this.containsDairy = containsDairy;}

    @Override
    public Product pickProduct(Product item) {
        if (item instanceof Chips chip) {
            if (Product.ShoppingCart.contains(chip)) {
                chip.setCartQuantity(chip.getCartQuantity() + 1);
            } else {
                chip.setCartQuantity(1);
                Product.ShoppingCart.add(chip);
            }
            if (!ChipsHolder.contains(chip)) {
                ChipsHolder.add(chip);
            }
        }
        return item;
    }

    @Override
    public void cancelOrder() {

    }
}