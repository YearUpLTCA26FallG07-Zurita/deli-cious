package com.pluralsight.StoreProduct;

import java.math.BigDecimal;

public class Chips extends Product{
    private double servingSize;
    private boolean containsGluten;
    private boolean containsDairy;

    public Chips(String name, BigDecimal priceTotal,
                 double servingSize, boolean containsGluten, boolean containsDairy) {

        super(name, priceTotal);
        this.servingSize = servingSize;
        this.containsGluten = containsGluten;
        this.containsDairy = containsDairy;

    }
    public double getServingSize() {return servingSize;}                                                                //Chips serving size
    public void setServingSize(double servingSize) {this.servingSize = servingSize;}

    public boolean isContainsGluten() {return containsGluten;}                                                          //Do these chips have gluten?
    public void setContainsGluten(boolean containsGluten) {this.containsGluten = containsGluten;}

    public boolean isContainsDairy() {return containsDairy;}                                                            //Do these chips have dairy?
    public void setContainsDairy(boolean containsDairy) {this.containsDairy = containsDairy;}
}
