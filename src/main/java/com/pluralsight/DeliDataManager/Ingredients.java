package com.pluralsight.DeliDataManager;

import java.util.ArrayList;
import java.util.Arrays;

public class Ingredients {

    private final ArrayList<String> breads = new ArrayList<>();
    private final ArrayList<String> meats = new ArrayList<>();
    private final ArrayList<String> cheeses = new ArrayList<>();
    private final ArrayList<String> regularToppings = new ArrayList<>();
    private final ArrayList<String> sauces = new ArrayList<>();

    public Ingredients() {
        breads.addAll(Arrays.asList(
                "White Bread", "Wheat Bread", "Rye Bread", "Wrap"));
        meats.addAll(Arrays.asList(
                "Steak", "Ham", "Salami", "Roast Beef", "Chicken", "Bacon"));
        cheeses.addAll(Arrays.asList(
                "American", "Provolone", "Cheddar", "Swiss"));
        regularToppings.addAll(Arrays.asList(
                "Lettuce", "Peppers", "Onions", "Tomatoes", "Jalapeños", "Cucumbers", "Pickles", "Guacamole", "Mushrooms"));
        sauces.addAll(Arrays.asList(
                "Mayo", "Mustard", "Ketchup", "Italian", "Thousand Island", "Vinaigrette"));
    }

    public ArrayList<String> getBreads() {return breads;}

    public ArrayList<String> getMeats() {return meats;}

    public ArrayList<String> getCheeses() {return cheeses;}

    public ArrayList<String> getRegularToppings() {return regularToppings;}

    public ArrayList<String> getSauces() {return sauces;}

}