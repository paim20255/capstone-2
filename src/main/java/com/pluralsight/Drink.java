package com.pluralsight;

public class Drink implements MenuItem{
    private Drinksize size;

    public Drink(Drinksize size) {
        this.size = size;
    }


    @Override
    public double getPrice() {
        if (size == Drinksize.SMALL) {
            return 2.00;
        }
        else if (size == Drinksize.MEDIUM) {
            return 2.50;
        }
        else if (size == Drinksize.LARGE) {
            return 3.00;
        }
        return 0;
    }

    public Drinksize getSize() {
        return size;
    }

}
