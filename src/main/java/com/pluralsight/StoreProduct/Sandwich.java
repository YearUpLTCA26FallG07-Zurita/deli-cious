package com.pluralsight.StoreProduct;

import com.pluralsight.DeliDataManager.Ingredients;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Sandwich extends Product {

    // ---------- FIELDS ----------
    private int                    breadSize;     // 4, 8, or 12 (inches)
    private Ingredients            bread;
    private ArrayList<Ingredients> meats    = new ArrayList<>();
    private ArrayList<Ingredients> cheeses  = new ArrayList<>();
    private ArrayList<Ingredients> toppings = new ArrayList<>();
    private ArrayList<Ingredients> sauces   = new ArrayList<>();
    private boolean                extraMeat;
    private boolean                extraCheese;
    private boolean                toasted;

    // ---------- CONSTRUCTOR ----------
    public Sandwich() {
        super(0, "Sandwich", 0, 0.0, BigDecimal.ZERO);
    }

    // ---------- GETTERS / SETTERS ----------
    public int getBreadSize() {return breadSize;}
    public void setBreadSize(int breadSize) {this.breadSize = breadSize;}

    public Ingredients getBread() {return bread;}
    public void setBread(Ingredients bread) {this.bread = bread;}

    public ArrayList<Ingredients> getMeats() {return meats;}
    public void setMeats(ArrayList<Ingredients> meats) {this.meats = meats;}

    public ArrayList<Ingredients> getCheeses() {return cheeses;}
    public void setCheeses(ArrayList<Ingredients> cheeses) {this.cheeses = cheeses;}

    public ArrayList<Ingredients> getToppings() {return toppings;}
    public void setToppings(ArrayList<Ingredients> toppings) {this.toppings = toppings;}

    public ArrayList<Ingredients> getSauces() {return sauces;}
    public void setSauces(ArrayList<Ingredients> sauces) {this.sauces = sauces;}

    public boolean isExtraMeat() {return extraMeat;}
    public void setExtraMeat(boolean extraMeat) {this.extraMeat = extraMeat;}

    public boolean isExtraCheese() {return extraCheese;}
    public void setExtraCheese(boolean extraCheese) {this.extraCheese = extraCheese;}

    public boolean isToasted() {return toasted;}
    public void setToasted(boolean toasted) {this.toasted = toasted;}

    // ---------- PRICING ----------
    @Override
    public BigDecimal getPriceTotal() {
        int step = Math.max(1, breadSize / 4);   // 4" = 1, 8" = 2, 12" = 3
        BigDecimal stepValue = BigDecimal.valueOf(step);
        BigDecimal total = Ingredients.getPriceForSize(bread, step);

        for (Ingredients meat : meats) {
            total = total.add(Ingredients.getPriceForSize(meat, step));
        }
        for (Ingredients cheese : cheeses) {
            total = total.add(Ingredients.getPriceForSize(cheese, step));
        }

        if (extraMeat && !meats.isEmpty()) {
            total = total.add(meats.get(0).getPriceExtra().multiply(stepValue));
        }
        if (extraCheese && !cheeses.isEmpty()) {
            total = total.add(cheeses.get(0).getPriceExtra().multiply(stepValue));
        }
        return total;
    }

    @Override
    public Product pickProduct(Product item) {
        if (!(item instanceof Sandwich order) || order.getBread() == null) {
            return null;
        }

        Sandwich sandwich = new Sandwich();
        sandwich.setBreadSize(order.getBreadSize());
        sandwich.setBread(order.getBread());
        sandwich.setMeats(new ArrayList<>(order.getMeats()));
        sandwich.setCheeses(new ArrayList<>(order.getCheeses()));
        sandwich.setToppings(new ArrayList<>(order.getToppings()));
        sandwich.setSauces(new ArrayList<>(order.getSauces()));
        sandwich.setExtraMeat(order.isExtraMeat() && !order.getMeats().isEmpty());
        sandwich.setExtraCheese(order.isExtraCheese() && !order.getCheeses().isEmpty());
        sandwich.setToasted(order.isToasted());
        return sandwich;
    }

}