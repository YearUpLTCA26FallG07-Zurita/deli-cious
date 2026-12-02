package com.pluralsight.StoreProduct;

import com.pluralsight.DeliDataManager.Ingredients;
import com.pluralsight.UserInterface.TextColors;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;

public class Sandwich extends Product{
    public Ingredients inventory;

    private int              breadSize;

    private Ingredients      breadType;
    private Ingredients      meat1;
    private Ingredients      meat2;
    private Ingredients      cheese1;
    private Ingredients      cheese2;
    private Ingredients      regularTopping1;
    private Ingredients      regularTopping2;
    private Ingredients      regularTopping3;
    private Ingredients      sauce1;
    private Ingredients      sauce2;

    private boolean     isToasted;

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
            }

    public Sandwich( int breadSize, String name, BigDecimal priceTotal, double servingSize,
                    Ingredients breadType, Ingredients meat1, Ingredients meat2,
                    Ingredients cheese1, Ingredients cheese2,
                    Ingredients regularTopping1, Ingredients regularTopping2, Ingredients regularTopping3,
                    Ingredients sauce1, Ingredients sauce2,
                    boolean isToasted)
    {
        super                   (name, priceTotal, servingSize);
        this.breadSize          = breadSize;
        this.breadType          = breadType;
        this.meat1              = meat1;
        this.meat2              = meat2;
        this.cheese1            = cheese1;
        this.cheese2            = cheese2;
        this.regularTopping1    = regularTopping1;
        this.regularTopping2    = regularTopping2;
        this.regularTopping3    = regularTopping3;
        this.sauce1             = sauce1;
        this.sauce2             = sauce2;
        this.isToasted          = isToasted;
    }

    @Override
    public Product newOrder(){

        return null;
    }

    public int getBreadSize() {return breadSize;}                                                                       //Size of bread
    public void setBreadSize(int breadSize) {this.breadSize = breadSize;}

    public Ingredients getBreadType() {return breadType;}                                                                    // Bread
    public void setBreadType(Ingredients breadType) {this.breadType = breadType;}

    public Ingredients getToppingMeat1() {return meat1;}                                                              //Meat Topping #1
    public void setToppingMeat1(Ingredients meat1) {this.meat1 = meat1;}

    public Ingredients getToppingMeat2() {return meat2;}                                                              //Meat Topping #2
    public void setToppingMeat2(Ingredients meat2) {this.meat2 = meat2;}

    public Ingredients getToppingCheese1() {return cheese1;}                                                          //Cheese Topping #1
    public void setToppingCheese1(Ingredients cheese1) {this.cheese1 = cheese1;}

    public Ingredients getToppingCheese2() {return cheese2;}                                                          //Cheese Topping #2
    public void setToppingCheese2(Ingredients cheese2) {this.cheese2 = cheese2;}

    public Ingredients getToppingRegular1() {return regularTopping1;}                                                        //Regular Topping #1
    public void setToppingRegular1(Ingredients regularTopping1) {this.regularTopping1 = regularTopping1;}

    public Ingredients getToppingRegular2() {return regularTopping2;}                                                        //Regular Topping #2
    public void setToppingRegular2(Ingredients regularTopping2) {this.regularTopping2 = regularTopping2;}

    public Ingredients getToppingRegular3() {return regularTopping3;}                                                        //Regular Topping #3
    public void setToppingRegular3(Ingredients regularTopping3) {this.regularTopping3 = regularTopping3;}

    public Ingredients getSauce1() {return sauce1;}                                                                          //Sauce #1
    public void setSauce1(Ingredients sauce1) {this.sauce1 = sauce1;}

    public Ingredients getSauce2() {return sauce2;}                                                                          //Sauce #2
    public void setSauce2(Ingredients sauce2) {this.sauce2 = sauce2;}

    public boolean isToasted() {return isToasted;}                                                                      //Bread needs to be toasted?
    public void setToasted(boolean toasted) {isToasted = toasted;}

    //Sandwich Building Methods
    public int processRequestBreadSize(int option){
        int breadSize = switch (option) {
            case 1 -> breadSize = 4;
            case 2 -> breadSize = 8;
            case 3 -> breadSize = 12;
            default ->
                    throw new IllegalArgumentException(TextColors.ERROR("ERROR: Please enter size selections from menu only."));
        };
        return breadSize;
    }
    public Ingredients processRequestMeatTopppings(int option, Ingredients meatOption1, String orderPreview, boolean wantsExtra){
        switch (option) {
            case 1 -> {
                meatOption1.setPrice(meatOption1.getPrice().add(meatOption1.getPriceExtra()));
            }
            case 2 -> {
                meatOption1.setWantsExtra(wantsExtra);
                for (Ingredients meat : inventory.getMeats()) {
                    System.out.println(meatOption1.toString(wantsExtra));
                }
//                TextColors.PAGE_HEADER(orderPreview = orderPreview + " w/ " + meatOption1.getName());
//                TextColors.INSTRUCT("Select another meat topping:");
            }
            case 3 -> TextColors.PAGE_HEADER(orderPreview = orderPreview + " w/ " + meatOption1.getName());
        }
        return null;
    }
}

