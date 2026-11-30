package com.pluralsight.StoreProduct;

import java.math.BigDecimal;

public abstract class Product {
    private String name;
    private BigDecimal priceTotal;

    public Product(String name, BigDecimal priceTotal) {
        this.name = name;
        this.priceTotal = priceTotal;

    }
}
