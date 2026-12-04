package com.pluralsight;

import java.util.ArrayList;

public class Pizza implements MenuItem{
    private Size size;
    private ArrayList<RegularTopping> regularToppings;
    private Crust crust;

    public Pizza(Size size) {
        this.size = size;
        regularToppings = new ArrayList<>();
    }

    public Size getSize() {
        return size;
    }

    public void addRegularTopping(RegularTopping regularToppings) {
        this.regularToppings.add(regularToppings);
    }

    @Override
    public double getPrice() {
        double total = 0;
        if (this.size == Size.SMALL) {
            total += 8.50;
        } else if (this.size == Size.MEDIUM) {
            total += 12.0;
        } else if (this.size == Size.LARGE) {
            total += 16.50;
        }
        return total;
    }

    public Crust getCrust() {
        return crust;
    }
}
