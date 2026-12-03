package com.pluralsight.StoreProduct;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;

public class Drink extends Product {

    private static final ArrayList<Drink> drinksInventory = new ArrayList<>();

    // Small price is default for all.
    public static final Drink DASANI_WATER             = new Drink( 1, "Dasani Water",                      0, 12.0, new BigDecimal("2.00"), false, false, "Bottle", false, 0);
    public static final Drink SIMPLY_LEMONADE          = new Drink( 2, "Simply Lemonade",                 150, 12.0, new BigDecimal("2.00"), false, false, "Bottle", false, 0);
    public static final Drink PURE_LEAF_SWEET_TEA      = new Drink( 3, "Pure Leaf Sweet Tea",             120, 12.0, new BigDecimal("2.00"), false, false, "Bottle", false, 0);
    public static final Drink COCA_COLA                = new Drink( 4, "Coca-Cola",                       140, 12.0, new BigDecimal("2.00"), false, false, "Bottle", false, 0);
    public static final Drink TROPICANA_ORANGE_JUICE   = new Drink( 5, "Tropicana Pure Premium",         170, 12.0, new BigDecimal("2.00"), false, false, "Bottle", false, 0);
    public static final Drink AW_ROOT_BEER             = new Drink( 6, "A&W Root Beer",                  160, 12.0, new BigDecimal("2.00"), false, false, "Bottle", false, 0);
    public static final Drink HORIZON_CHOCOLATE_MILK   = new Drink( 7, "Horizon Organic Chocolate Milk", 150, 12.0, new BigDecimal("2.00"), false, true,  "Bottle", false, 0);
    public static final Drink STARBUCKS_ICED_LATTE     = new Drink( 8, "Starbucks Bottled Caffè Latte",  200, 12.0, new BigDecimal("2.00"), false, true,  "Bottle", false, 0);
    public static final Drink CORE_POWER_VANILLA       = new Drink( 9, "Fairlife Core Power Vanilla",    170, 12.0, new BigDecimal("2.00"), false, true,  "Bottle", false, 0);
    public static final Drink STONYFIELD_SMOOTHIE      = new Drink(10, "Stonyfield Organic Smoothie",    200, 12.0, new BigDecimal("2.00"), false, true,  "Bottle", false, 0);
    public static final Drink OATLY_BARISTA_LATTE      = new Drink(11, "Oatly Barista Edition",          180, 12.0, new BigDecimal("2.00"), true,  false, "Cup",    false, 0);
    public static final Drink ITO_EN_BARLEY_TEA        = new Drink(12, "Ito En Roasted Barley Tea",        0, 12.0, new BigDecimal("2.00"), true,  false, "Bottle", false, 0);
    public static final Drink MALTA_GOYA               = new Drink(13, "Malta Goya",                     190, 12.0, new BigDecimal("2.00"), true,  false, "Bottle", false, 0);
    public static final Drink OVALTINE_RICH_CHOCOLATE  = new Drink(14, "Ovaltine Rich Chocolate",        250, 12.0, new BigDecimal("2.00"), true,  true,  "Cup",    false, 0);
    public static final Drink DQ_OREO_SHAKE            = new Drink(15, "Dairy Queen Oreo Shake",         560, 12.0, new BigDecimal("2.00"), true,  true,  "Cup",    false, 0);

    static {
        drinksInventory.addAll(Arrays.asList(
                DASANI_WATER, SIMPLY_LEMONADE, PURE_LEAF_SWEET_TEA, COCA_COLA, TROPICANA_ORANGE_JUICE,
                AW_ROOT_BEER, HORIZON_CHOCOLATE_MILK, STARBUCKS_ICED_LATTE, CORE_POWER_VANILLA,
                STONYFIELD_SMOOTHIE, OATLY_BARISTA_LATTE, ITO_EN_BARLEY_TEA, MALTA_GOYA,
                OVALTINE_RICH_CHOCOLATE, DQ_OREO_SHAKE));
    }

    private boolean containsGluten;
    private boolean containsDairy;
    private String  containerSize;
    private boolean isDiet;

    public Drink() {
        super(0, "Drink", 0, 0.0, BigDecimal.ZERO);
        this.containsGluten = false;
        this.containsDairy  = false;
        this.containerSize  = "Cup";
        this.isDiet         = false;
    }

    public Drink(int id, String name, int calories, double servingSize, BigDecimal priceTotal,
                 boolean containsGluten, boolean containsDairy,
                 String containerSize, boolean isDiet, int cartQuantity) {
        super(id, name, calories, servingSize, priceTotal);
        this.containsGluten = containsGluten;
        this.containsDairy  = containsDairy;
        this.containerSize  = containerSize;
        this.isDiet         = isDiet;
    }

    public static ArrayList<Product> DrinksHolder = new ArrayList<>();
    
    // size: 1 = small, 2 = medium, 3 = large
    public static Drink getPriceForSize(Drink drink, int size) {
        switch (size) {
            case 1 -> {
                drink.setPriceTotal(BigDecimal.valueOf(2.00));
                drink.setContainerSize("Small");
            }
            case 2 -> {
                drink.setPriceTotal(BigDecimal.valueOf(2.50));
                drink.setContainerSize("Medium");
            }
            case 3 -> {
                drink.setPriceTotal(BigDecimal.valueOf(3.00));
                drink.setContainerSize("Large");
            }
            default -> {}
        }
        return drink;
    }

    public static ArrayList<Drink> getDrinksInventory() {return drinksInventory;}

    public boolean isContainsGluten() {return containsGluten;}
    public void setContainsGluten(boolean containsGluten) {this.containsGluten = containsGluten;}

    public boolean isContainsDairy() {return containsDairy;}
    public void setContainsDairy(boolean containsDairy) {this.containsDairy = containsDairy;}

    public String getContainerSize() {return containerSize;}
    public void setContainerSize(String containerSize) {this.containerSize = containerSize;}

    public boolean isDiet() {return isDiet;}
    public void setDiet(boolean diet) {isDiet = diet;}


    @Override
    public Product pickProduct(Product item){
        if (item instanceof Drink drink) {
            if (Product.ShoppingCart.contains(drink)) {
                drink.setCartQuantity(drink.getCartQuantity() + 1);
            } else {
                drink.setCartQuantity(1);
                Product.ShoppingCart.add(drink);
            }
            if (!DrinksHolder.contains(drink)) {
                DrinksHolder.add(drink);
            }
        }
        return item;
    };
    @Override
    public void cancelOrder() {

    }
}