package com.pluralsight;

public class Drink implements MenuItem {
    private Size size;
    private String flavor;

    public Drink(Size size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }


    @Override
    public double getPrice() {
        if (size == Size.SMALL) {
            return 2.00;
        } else if (size == Size.MEDIUM) {
            return 2.50;
        } else if (size == Size.LARGE) {
            return 3.00;
        }
        return 0;
    }

    public Size getSize() {
        return size;
    }

    public String getFlavor() {
        return flavor;
    }
}
