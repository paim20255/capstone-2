package com.pluralsight;

import java.util.ArrayList;

public class Order {
    //private ArrayList<MenuItem> items;
    private ArrayList<Drink> drinks = new ArrayList<>();
    private ArrayList<GarlicKnots> garlicKnots = new ArrayList<>();
    private ArrayList<Pizza> pizza = new ArrayList<>();

    public void addDrink(Drink drinks) {
        this.drinks.add(drinks);
    }

    public double getTotal() {
        double total = 0;

        for (Drink drink : this.drinks) {
            total += drink.getPrice();

        }
        for (GarlicKnots garlicKnots : this.garlicKnots) {
            total += garlicKnots.getPrice();
        }
        for (Pizza pizza : this.pizza) {
            total += pizza.getPrice();
        }
        return total;
    }

    public void addGarlicKnots(GarlicKnots garlicKnots) {
        this.garlicKnots.add(garlicKnots);

    }

    public void addPizza(Pizza pizza) {
        this.pizza.add(pizza);

    }


}
