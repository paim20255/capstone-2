package com.pluralsight;

import java.util.ArrayList;

public class Order {
    //private ArrayList<MenuItem> items;
    private ArrayList<Drink> drinks = new ArrayList<>();



    public void addDrink(Drink drinks) {
        this.drinks.add(drinks);
    }

    public double getTotal() {
        double total = 0;

        for (Drink drink : this.drinks) {
            total += drink.getPrice();

        }
        return total;
    }




}
