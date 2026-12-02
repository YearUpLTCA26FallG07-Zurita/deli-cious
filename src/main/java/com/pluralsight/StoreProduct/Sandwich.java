package com.pluralsight.StoreProduct;

import com.pluralsight.DeliDataManager.Ingredients;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;

public class Sandwich extends Product{
    public Ingredients inventory;

    private int         breadSize;

    private String      breadType;
    private String      meat1;
    private String      meat2;
    private String      cheese1;
    private String      cheese2;
    private String      regularTopping1;
    private String      regularTopping2;
    private String      regularTopping3;
    private String      sauce1;
    private String      sauce2;

    private boolean     isToasted;
    private boolean     wantsExtraMeat;
    private boolean     wantsExtraCheese;
    private boolean     wantsExtraSauce;

    //Parameterless constructor
    public Sandwich() {
        super("Sandwich", BigDecimal.ZERO, 0.0);   // name, priceTotal, servingSize
        this.breadSize          = 0;
        this.breadType          = null;
        this.meat1              = null;
        this.meat2              = null;
        this.cheese1            = null;
        this.cheese2            = null;
        this.regularTopping1    = null;
        this.regularTopping2    = null;
        this.regularTopping3    = null;
        this.sauce1             = null;
        this.sauce2             = null;
        this.isToasted          = false;
        this.wantsExtraMeat     = false;
        this.wantsExtraCheese   = false;
        this.wantsExtraSauce    = false;
    }

    public Sandwich( int breadSize, String name, BigDecimal priceTotal, double servingSize,                              // Super constructor
                    String breadType, String meat1, String meat2,                                         // Bread and meat options
                    String cheese1, String cheese2,                                                       // Cheese options
                    String regularTopping1, String regularTopping2, String regularTopping3,                             // Regular topping options
                    String sauce1, String sauce2,                                                                       // Sauce options
                    boolean isToasted, boolean wantsExtraMeat, boolean wantsExtraCheese, boolean wantsExtraSauce)       // Extra add-on checkers
    {
        super                   (name, priceTotal, servingSize);
        this.breadSize          = breadSize;
        this.breadType          = breadType;
        this.meat1              = meat1;
        this.meat2              = meat2;
        this.cheese1            = cheese1;
        this.cheese2             = cheese2;
        this.regularTopping1    = regularTopping1;
        this.regularTopping2    = regularTopping2;
        this.regularTopping3    = regularTopping3;
        this.sauce1             = sauce1;
        this.sauce2             = sauce2;
        this.isToasted          = isToasted;
        this.wantsExtraMeat     = wantsExtraMeat;
        this.wantsExtraCheese   = wantsExtraCheese;
        this.wantsExtraSauce    = wantsExtraSauce;
    }
    public BigDecimal extraMeat(boolean wantsExtraMeat){

    }

    @Override
    public Product newOrder(){

        return null;
    }

    public int getBreadSize() {return breadSize;}                                                                       //Size of bread
    public void setBreadSize(int breadSize) {this.breadSize = breadSize;}

    public String getBreadType() {return breadType;}                                                                    // Bread
    public void setBreadType(String breadType) {this.breadType = breadType;}

    public String getToppingMeat1() {return meat1;}                                                              //Meat Topping #1
    public void setToppingMeat1(String meat1) {this.meat1 = meat1;}

    public String getToppingMeat2() {return meat2;}                                                              //Meat Topping #2
    public void setToppingMeat2(String meat2) {this.meat2 = meat2;}

    public String getToppingCheese1() {return cheese1;}                                                          //Cheese Topping #1
    public void setToppingCheese1(String cheese1) {this.cheese1 = cheese1;}

    public String getToppingCheese2() {return cheese2;}                                                          //Cheese Topping #2
    public void setToppingCheese2(String cheese2) {this.cheese2 = cheese2;}

    public String getToppingRegular1() {return regularTopping1;}                                                        //Regular Topping #1
    public void setToppingRegular1(String regularTopping1) {this.regularTopping1 = regularTopping1;}

    public String getToppingRegular2() {return regularTopping2;}                                                        //Regular Topping #2
    public void setToppingRegular2(String regularTopping2) {this.regularTopping2 = regularTopping2;}

    public String getToppingRegular3() {return regularTopping3;}                                                        //Regular Topping #3
    public void setToppingRegular3(String regularTopping3) {this.regularTopping3 = regularTopping3;}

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

