package com.pluralsight.StoreProduct;

import com.pluralsight.DeliDataManager.Ingredients;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Sandwich extends Product {
    public Ingredients inventory = new Ingredients();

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

    public static ArrayList<Product> SandwichHolder = new ArrayList<>();

    // ---------- CONSTRUCTORS ----------
    public Sandwich() {
        super(0, "Sandwich", 0, 0.0, BigDecimal.ZERO);
    }

    // Kept so testOrder() still works; nulls are skipped
    public Sandwich(int id, String name, int calories, double servingSize, BigDecimal priceTotal,
                    int breadSize, Ingredients bread,
                    Ingredients meat1, Ingredients meat2,
                    Ingredients cheese1, Ingredients cheese2,
                    Ingredients regularTopping1, Ingredients regularTopping2, Ingredients regularTopping3,
                    Ingredients sauce1, Ingredients sauce2,
                    boolean toasted) {
        super(id, name, calories, servingSize, priceTotal);
        this.breadSize = breadSize;
        this.bread     = bread;
        this.toasted   = toasted;
        addIfPresent(meats, meat1);
        addIfPresent(meats, meat2);
        addIfPresent(cheeses, cheese1);
        addIfPresent(cheeses, cheese2);
        addIfPresent(toppings, regularTopping1);
        addIfPresent(toppings, regularTopping2);
        addIfPresent(toppings, regularTopping3);
        addIfPresent(sauces, sauce1);
        addIfPresent(sauces, sauce2);
    }

    private void addIfPresent(ArrayList<Ingredients> list, Ingredients item) {
        if (item != null) {
            list.add(item);
        }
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
    private int getSizeStep() {
        return Math.max(1, breadSize / 4);
    }

    public BigDecimal getSandwichPrice() {
        int step = getSizeStep();
        BigDecimal total = Ingredients.getPriceForSize(bread, step);

        total = addPrices(total, meats, step);
        total = addPrices(total, cheeses, step);
        total = addPrices(total, toppings, step);   // $0, kept in case prices change
        total = addPrices(total, sauces, step);

        BigDecimal stepValue = BigDecimal.valueOf(step);
        if (extraMeat && !meats.isEmpty()) {
            total = total.add(meats.get(0).getPriceExtra().multiply(stepValue));
        }
        if (extraCheese && !cheeses.isEmpty()) {
            total = total.add(cheeses.get(0).getPriceExtra().multiply(stepValue));
        }
        return total;
    }

    private BigDecimal addPrices(BigDecimal total, ArrayList<Ingredients> list, int step) {
        for (Ingredients item : list) {
            total = total.add(Ingredients.getPriceForSize(item, step));
        }
        return total;
    }

    @Override
    public BigDecimal getPriceTotal() {
        return getSandwichPrice();   // checkout and displayCart use this
    }

    @Override
    public Product pickProduct(Product item) {
        return null;
    }
}