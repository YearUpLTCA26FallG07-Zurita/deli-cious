package com.pluralsight.StoreProduct;

import com.pluralsight.DeliDataManager.Ingredients;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;

public class Sandwich extends Product{
    public Ingredients inventory;

    private String      breadType;
    private int         breadSize;
    private String      toppingMeat1;
    private String      toppingMeat2;
    private String      toppingCheese1;
    private String      toppingCheese2;
    private String      toppingRegular1;
    private String      toppingRegular2;
    private String      toppingRegular3;
    private String      sauce1;
    private String      sauce2;

    private boolean     isToasted;
    private boolean     wantsExtraMeat;
    private boolean     wantsExtraCheese;
    private boolean     wantsExtraSauce;

    //Parameterless constructor
    public Sandwich() {
        super("Sandwich", BigDecimal.ZERO, 0.0);   // name, priceTotal, servingSize
        this.breadType          = "White";
        this.breadSize          = 4;
        this.toppingMeat1       = null;
        this.toppingMeat2       = null;
        this.toppingCheese1     = null;
        this.toppingCheese2     = null;
        this.toppingRegular1    = null;
        this.toppingRegular2    = null;
        this.toppingRegular3    = null;
        this.sauce1             = null;
        this.sauce2             = null;
        this.isToasted          = false;
        this.wantsExtraMeat     = false;
        this.wantsExtraCheese   = false;
        this.wantsExtraSauce    = false;
    }

    public Sandwich(String name, int breadSize, BigDecimal priceTotal, double servingSize,                              // Super constructor
                    String breadType, String toppingMeat1, String toppingMeat2,                                         // Bread and meat options
                    String toppingCheese1, String toppingCheese2,                                                       // Cheese options
                    String toppingRegular1, String toppingRegular2, String toppingRegular3,                             // Regular topping options
                    String sauce1, String sauce2,                                                                       // Sauce options
                    boolean isToasted, boolean wantsExtraMeat, boolean wantsExtraCheese, boolean wantsExtraSauce)       // Extra add-on checkers
    {
        super                   (name, priceTotal, servingSize);
        this.breadType          = breadType;
        this.breadSize          = breadSize;
        this.toppingMeat1       = toppingMeat1;
        this.toppingMeat2       = toppingMeat2;
        this.toppingCheese1     = toppingCheese1;
        this.toppingCheese2     = toppingCheese2;
        this.toppingRegular1    = toppingRegular1;
        this.toppingRegular2    = toppingRegular2;
        this.toppingRegular3    = toppingRegular3;
        this.sauce1             = sauce1;
        this.sauce2             = sauce2;
        this.isToasted          = isToasted;
        this.wantsExtraMeat     = wantsExtraMeat;
        this.wantsExtraCheese   = wantsExtraCheese;
        this.wantsExtraSauce    = wantsExtraSauce;
    }
    @Override
    public Product newOrder(){

        return null;
    }

    public String getBreadType() {return breadType;}                                                                    // Bread
    public void setBreadType(String breadType) {this.breadType = breadType;}

    public int getBreadSize() {return breadSize;}                                                                       //Size of bread
    public void setBreadSize(int breadSize) {this.breadSize = breadSize;}

    public String getToppingMeat1() {return toppingMeat1;}                                                              //Meat Topping #1
    public void setToppingMeat1(String toppingMeat1) {this.toppingMeat1 = toppingMeat1;}

    public String getToppingMeat2() {return toppingMeat2;}                                                              //Meat Topping #2
    public void setToppingMeat2(String toppingMeat2) {this.toppingMeat2 = toppingMeat2;}

    public String getToppingCheese1() {return toppingCheese1;}                                                          //Cheese Topping #1
    public void setToppingCheese1(String toppingCheese1) {this.toppingCheese1 = toppingCheese1;}

    public String getToppingCheese2() {return toppingCheese2;}                                                          //Cheese Topping #2
    public void setToppingCheese2(String toppingCheese2) {this.toppingCheese2 = toppingCheese2;}

    public String getToppingRegular1() {return toppingRegular1;}                                                        //Regular Topping #1
    public void setToppingRegular1(String toppingRegular1) {this.toppingRegular1 = toppingRegular1;}

    public String getToppingRegular2() {return toppingRegular2;}                                                        //Regular Topping #2
    public void setToppingRegular2(String toppingRegular2) {this.toppingRegular2 = toppingRegular2;}

    public String getToppingRegular3() {return toppingRegular3;}                                                        //Regular Topping #3
    public void setToppingRegular3(String toppingRegular3) {this.toppingRegular3 = toppingRegular3;}

    public String getSauce1() {return sauce1;}                                                                          //Sauce #1
    public void setSauce1(String sauce1) {this.sauce1 = sauce1;}

    public String getSauce2() {return sauce2;}                                                                          //Sauce #2
    public void setSauce2(String sauce2) {this.sauce2 = sauce2;}

    public boolean isToasted() {return isToasted;}                                                                      //Bread needs to be toasted?
    public void setToasted(boolean toasted) {isToasted = toasted;}

    public boolean isWantsExtraMeat() {return wantsExtraMeat;}                                                          //Customer wants extra meat?
    public void setWantsExtraMeat(boolean wantsExtraMeat) {this.wantsExtraMeat = wantsExtraMeat;}

    public boolean isWantsExtraCheese() {return wantsExtraCheese;}                                                      //Customer wants extra cheese?
    public void setWantsExtraCheese(boolean wantsExtraCheese) {this.wantsExtraCheese = wantsExtraCheese;}

    public boolean isWantsExtraSauce() {return wantsExtraSauce;}                                                        //Customer wants extra sauce?
    public void setWantsExtraSauce(boolean wantsExtraSauce) {this.wantsExtraSauce = wantsExtraSauce;}

}

