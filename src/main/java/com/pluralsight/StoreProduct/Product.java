package com.pluralsight.StoreProduct;

import java.math.BigDecimal;

public abstract class Product {
    private String name;
    private BigDecimal priceTotal;
    private double servingSize;

    public Product(String name, BigDecimal priceTotal, double servingSize) {
        this.name = name;
        this.priceTotal = priceTotal;
        this.servingSize = servingSize;

    }
    public abstract Product newOrder();
}
