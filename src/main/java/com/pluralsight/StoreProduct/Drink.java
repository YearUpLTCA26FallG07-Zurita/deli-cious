package com.pluralsight.StoreProduct;

import java.math.BigDecimal;

public class Drink extends Product{
        private String containerSize;
        private boolean isDiet;

    // Drink
    public Drink() {
        super("Drink", BigDecimal.ZERO, 0.0);        // matches the 2-arg Product constructor Drink already uses
        this.containerSize = "Cup";
        this.isDiet        = false;
    }

        public Drink(String name, BigDecimal priceTotal, double servingSize,
                 String containerSize, boolean isDiet) {

        super(name, priceTotal, servingSize);
        this.containerSize = containerSize;
        this.isDiet = isDiet;

    }


    public String getContainerSize() {return containerSize;}                                                            //Drink container size (cup or bottle)
    public void setContainerSize(String containerSize) {this.containerSize = containerSize;}

    public boolean isDiet() {return isDiet;}                                                                            //Is this a diet drink?
    public void setDiet(boolean diet) {isDiet = diet;}

    @Override
    public Product newOrder(){
        return null;
    }
}
