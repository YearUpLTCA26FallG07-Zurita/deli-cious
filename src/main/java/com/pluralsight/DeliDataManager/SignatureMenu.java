package com.pluralsight.DeliDataManager;

import com.pluralsight.StoreProduct.Sandwich;

import java.util.ArrayList;
import java.util.List;

public class SignatureMenu extends Sandwich {
    private String signatureName;

    public SignatureMenu(int choice) {
        switch (choice) {
            case 1 -> {
                signatureName = "American Boy";
                setBreadSize(8);
                setBread(Ingredients.WHITE_BREAD);
                setMeats(new ArrayList<>(List.of(Ingredients.HAM, Ingredients.BACON)));
                setExtraMeat(true);
                setCheeses(new ArrayList<>(List.of(Ingredients.AMERICAN)));
                setExtraCheese(true);
                setToppings(new ArrayList<>(List.of(Ingredients.LETTUCE, Ingredients.PEPPERS,
                        Ingredients.TOMATOES, Ingredients.PICKLES)));
                setSauces(new ArrayList<>(List.of(Ingredients.MAYO)));
            }
            case 2 -> {
                signatureName = "The Meat Mountain";
                setBreadSize(12);
                setBread(Ingredients.WHEAT_BREAD);
                setMeats(new ArrayList<>(List.of(Ingredients.STEAK, Ingredients.HAM, Ingredients.SALAMI,
                        Ingredients.ROAST_BEEF, Ingredients.CHICKEN, Ingredients.BACON)));
                setExtraMeat(true);
                setToppings(new ArrayList<>(List.of(Ingredients.GUACAMOLE)));
                setSauces(new ArrayList<>(List.of(Ingredients.KETCHUP)));
            }
            case 3 -> {
                signatureName = "The Cheese++";
                setBreadSize(8);
                setBread(Ingredients.WHITE_BREAD);
                setMeats(new ArrayList<>(List.of(Ingredients.CHICKEN, Ingredients.BACON)));
                setCheeses(new ArrayList<>(List.of(Ingredients.AMERICAN, Ingredients.PROVOLONE,
                        Ingredients.CHEDDAR, Ingredients.SWISS)));
                setToppings(new ArrayList<>(List.of(Ingredients.PICKLES)));
                setSauces(new ArrayList<>(List.of(Ingredients.MAYO)));
            }
            case 4 -> {
                signatureName = "El Isaelito";
                setBreadSize(12);
                setBread(Ingredients.WRAP);
                setMeats(new ArrayList<>(List.of(Ingredients.HAM, Ingredients.SALAMI)));
                setExtraMeat(true);
                setCheeses(new ArrayList<>(List.of(Ingredients.SWISS)));
                setToppings(new ArrayList<>(List.of(Ingredients.GUACAMOLE, Ingredients.LETTUCE,
                        Ingredients.TOMATOES)));
                setSauces(new ArrayList<>(List.of(Ingredients.MAYO, Ingredients.KETCHUP)));
            }
        }
    }

    @Override
    public String getName() {
        return signatureName;
    }
}