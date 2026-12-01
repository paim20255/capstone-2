package com.pluralsight;

public class Drink implements MenuItem {
    private Drinksize size;
    private String flavor;

    public Drink(Drinksize size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }


    @Override
    public double getPrice() {
        if (size == Drinksize.SMALL) {
            return 2.00;
        } else if (size == Drinksize.MEDIUM) {
            return 2.50;
        } else if (size == Drinksize.LARGE) {
            return 3.00;
        }
        return 0;
    }

    public Drinksize getSize() {
        return size;
    }

    public String getFlavor() {
        return flavor;
    }
}
