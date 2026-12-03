package com.pluralsight.StoreProduct;

import com.pluralsight.DeliDataManager.Ingredients;
import com.pluralsight.UserInterface.TextColors;

import java.math.BigDecimal;

import static com.pluralsight.UserInterface.UserInterface.SandwichBuild;

public class Sandwich extends Product {
    public Ingredients inventory = new Ingredients();

    // ---------- FIELDS ----------
    private int          breadSize;       // 4, 8, or 12 (inches)
    private Ingredients  breadType;
    private Ingredients  meat1;
    private Ingredients  meat2;
    private Ingredients  cheese1;
    private Ingredients  cheese2;
    private Ingredients  regularTopping1;
    private Ingredients  regularTopping2;
    private Ingredients  regularTopping3;
    private Ingredients  sauce1;
    private Ingredients  sauce2;
    private boolean      isToasted;

    // ---------- CONSTRUCTORS (Product values first, then extras) ----------
    public Sandwich() {
        super(0, "Sandwich", 0, 0.0, BigDecimal.ZERO);
        this.breadSize       = 0;
        this.breadType       = null;
        this.meat1           = null;
        this.meat2           = null;
        this.cheese1         = null;
        this.cheese2         = null;
        this.regularTopping1 = null;
        this.regularTopping2 = null;
        this.regularTopping3 = null;
        this.sauce1          = null;
        this.sauce2          = null;
        this.isToasted       = false;
    }

    public Sandwich(int id, String name, int calories, double servingSize, BigDecimal priceTotal,
                    int breadSize, Ingredients breadType,
                    Ingredients meat1, Ingredients meat2,
                    Ingredients cheese1, Ingredients cheese2,
                    Ingredients regularTopping1, Ingredients regularTopping2, Ingredients regularTopping3,
                    Ingredients sauce1, Ingredients sauce2,
                    boolean isToasted) {
        super(id, name, calories, servingSize, priceTotal);
        this.breadSize       = breadSize;
        this.breadType       = breadType;
        this.meat1           = meat1;
        this.meat2           = meat2;
        this.cheese1         = cheese1;
        this.cheese2         = cheese2;
        this.regularTopping1 = regularTopping1;
        this.regularTopping2 = regularTopping2;
        this.regularTopping3 = regularTopping3;
        this.sauce1          = sauce1;
        this.sauce2          = sauce2;
        this.isToasted       = isToasted;
    }

    public int getBreadSize() {return breadSize;}
    public void setBreadSize(int breadSize) {this.breadSize = breadSize;}

    public Ingredients getBreadType() {return breadType;}
    public void setBreadType(Ingredients breadType) {this.breadType = breadType;}

    public Ingredients getToppingMeat1() {return meat1;}
    public void setToppingMeat1(Ingredients meat1) {this.meat1 = meat1;}

    public Ingredients getToppingMeat2() {return meat2;}
    public void setToppingMeat2(Ingredients meat2) {this.meat2 = meat2;}

    public Ingredients getToppingCheese1() {return cheese1;}
    public void setToppingCheese1(Ingredients cheese1) {this.cheese1 = cheese1;}

    public Ingredients getToppingCheese2() {return cheese2;}
    public void setToppingCheese2(Ingredients cheese2) {this.cheese2 = cheese2;}

    public Ingredients getToppingRegular1() {return regularTopping1;}
    public void setToppingRegular1(Ingredients regularTopping1) {this.regularTopping1 = regularTopping1;}

    public Ingredients getToppingRegular2() {return regularTopping2;}
    public void setToppingRegular2(Ingredients regularTopping2) {this.regularTopping2 = regularTopping2;}

    public Ingredients getToppingRegular3() {return regularTopping3;}
    public void setToppingRegular3(Ingredients regularTopping3) {this.regularTopping3 = regularTopping3;}

    public Ingredients getSauce1() {return sauce1;}
    public void setSauce1(Ingredients sauce1) {this.sauce1 = sauce1;}

    public Ingredients getSauce2() {return sauce2;}
    public void setSauce2(Ingredients sauce2) {this.sauce2 = sauce2;}

    public boolean isToasted() {return isToasted;}
    public void setToasted(boolean toasted) {isToasted = toasted;}

    private int getSizeStep() {
        return Math.max(1, breadSize / 4);
    }

    public BigDecimal getSandwichPrice() {
        int size = getSizeStep();
        BigDecimal total = Ingredients.getPriceForSize(breadType, size);
        for (Ingredients ingredient : SandwichBuild) {
            total = total.add(Ingredients.getPriceForSize(ingredient, size));
        }
        return total;
    }

    @Override
    public Product addToOrder(Product item, int option){
        return null;
    }

    @Override
    public void cancelOrder() {
        System.out.println("Order canceled.");
    }
}
