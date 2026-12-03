package com.pluralsight.StoreProduct;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;

public class Drink extends Product {

    private static final ArrayList<Drink> drinksInventory = new ArrayList<>();

    // Small price is default for all.
    public static final Drink COCA_COLA            = new Drink( 1, "Coca-Cola",                 140, 12.0, new BigDecimal("2.00"), false, false, "Small", false, 0);
    public static final Drink DIET_COKE            = new Drink( 2, "Diet Coke",                   0, 12.0, new BigDecimal("2.00"), false, false, "Small", true,  0);
    public static final Drink COKE_ZERO            = new Drink( 3, "Coke Zero Sugar",             0, 12.0, new BigDecimal("2.00"), false, false, "Small", true,  0);
    public static final Drink SPRITE               = new Drink( 4, "Sprite",                    140, 12.0, new BigDecimal("2.00"), false, false, "Small", false, 0);
    public static final Drink DR_PEPPER            = new Drink( 5, "Dr Pepper",                 150, 12.0, new BigDecimal("2.00"), false, false, "Small", false, 0);
    public static final Drink FANTA_ORANGE         = new Drink( 6, "Fanta Orange",              160, 12.0, new BigDecimal("2.00"), false, false, "Small", false, 0);
    public static final Drink MOUNTAIN_DEW         = new Drink( 7, "Mountain Dew",              170, 12.0, new BigDecimal("2.00"), false, false, "Small", false, 0);
    public static final Drink PEPSI                = new Drink( 8, "Pepsi",                     150, 12.0, new BigDecimal("2.00"), false, false, "Small", false, 0);
    public static final Drink BARQS_ROOT_BEER      = new Drink( 9, "Barq's Root Beer",          160, 12.0, new BigDecimal("2.00"), false, false, "Small", false, 0);
    public static final Drink MINUTE_MAID_LEMONADE = new Drink(10, "Minute Maid Lemonade",     150, 12.0, new BigDecimal("2.00"), false, false, "Small", false, 0);
    public static final Drink SWEET_TEA            = new Drink(11, "Sweet Tea",                 120, 12.0, new BigDecimal("2.00"), false, false, "Small", false, 0);
    public static final Drink UNSWEETENED_TEA      = new Drink(12, "Unsweetened Iced Tea",        0, 12.0, new BigDecimal("2.00"), false, false, "Small", false, 0);
    public static final Drink HI_C_FRUIT_PUNCH     = new Drink(13, "Hi-C Fruit Punch",          150, 12.0, new BigDecimal("2.00"), false, false, "Small", false, 0);
    public static final Drink POWERADE_MOUNTAIN    = new Drink(14, "Powerade Mountain Blast",    80, 12.0, new BigDecimal("2.00"), false, false, "Small", false, 0);
    public static final Drink DASANI_WATER         = new Drink(15, "Dasani Water",                0, 12.0, new BigDecimal("2.00"), false, false, "Small", false, 0);

    static {
        drinksInventory.addAll(Arrays.asList(
                COCA_COLA, DIET_COKE, COKE_ZERO, SPRITE, DR_PEPPER, FANTA_ORANGE, MOUNTAIN_DEW, PEPSI,
                BARQS_ROOT_BEER, MINUTE_MAID_LEMONADE, SWEET_TEA, UNSWEETENED_TEA, HI_C_FRUIT_PUNCH,
                POWERADE_MOUNTAIN, DASANI_WATER));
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