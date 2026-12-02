package com.pluralsight;

import java.util.ArrayList;

public class Pizza implements MenuItem{
    private Size size;
    private ArrayList<RegularTopping> regularToppings = new ArrayList<>();

    public Pizza(Size size) {
        this.size = size;
    }


    @Override
    public double getPrice() {
        double total = 0;
        return 0;
    }
}
