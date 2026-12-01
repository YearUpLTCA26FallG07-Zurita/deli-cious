package com.pluralsight.StoreProduct;

import java.math.BigDecimal;

public class Chips extends Product{
    private boolean containsGluten;
    private boolean containsDairy;

    // Chips
    public Chips() {
        super("Chips", BigDecimal.ZERO, 0.0);   // name, priceTotal, servingSize
        this.containsGluten = false;
        this.containsDairy  = false;
    }

    public Chips(String name, BigDecimal priceTotal, double servingSize,
                 boolean containsGluten, boolean containsDairy) {

        super(name, priceTotal, servingSize);
        this.containsGluten = containsGluten;
        this.containsDairy = containsDairy;

    }

    public boolean isContainsGluten() {return containsGluten;}                                                          //Do these chips have gluten?
    public void setContainsGluten(boolean containsGluten) {this.containsGluten = containsGluten;}

    public boolean isContainsDairy() {return containsDairy;}                                                            //Do these chips have dairy?
    public void setContainsDairy(boolean containsDairy) {this.containsDairy = containsDairy;}

    @Override
    public Product newOrder(){
        return null;
    }
}
