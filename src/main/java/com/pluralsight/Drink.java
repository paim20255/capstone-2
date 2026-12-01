package com.pluralsight;

public class Drink implements MenuItem{
    private Drinksize size;

    public Drink(Drinksize size) {
        this.size = size;
    }


    @Override
    public double getPrice() {
        return 0;
    }

    public Drinksize getSize() {
        return size;
    }

}
