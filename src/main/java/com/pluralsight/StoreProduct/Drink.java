package com.pluralsight.StoreProduct;

import java.math.BigDecimal;

public class Drink extends Product{
        private String containerSize;
        private double servingSize;
        private boolean isDiet;

    public Drink(String name, BigDecimal priceTotal,
                 String containerSize, double servingSize, boolean isDiet) {

        super(name, priceTotal);
        this.servingSize = servingSize;
        this.containerSize = containerSize;
        this.isDiet = isDiet;

    }

    public double getServingSize() {return servingSize;}                                                                //Drink serving size
    public void setServingSize(double servingSize) {this.servingSize = servingSize;}

    public String getContainerSize() {return containerSize;}                                                            //Drink container size (cup or bottle)
    public void setContainerSize(String containerSize) {this.containerSize = containerSize;}

    public boolean isDiet() {return isDiet;}                                                                            //Is this a diet drink?
    public void setDiet(boolean diet) {isDiet = diet;}
}
