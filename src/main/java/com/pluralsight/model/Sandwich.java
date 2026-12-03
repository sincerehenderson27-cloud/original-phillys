package com.pluralsight.model;

import com.pluralsight.enums.SandwichType;
import com.pluralsight.enums.Size;
import com.pluralsight.enums.SpecialOption;

import java.util.ArrayList;
import java.util.List;

public class Sandwich extends Product {

    private SandwichType sandwichType;
    private Size size;
    private List<Topping> toppings;
    private SpecialOption specialOption;

    public Sandwich(String name,
                    SandwichType sandwichType,
                    Size size
                    ) {

        super(name);

        this.sandwichType = sandwichType;
        this.size = size;
        this.toppings = new ArrayList<>();
        this.specialOption = SpecialOption.NONE;
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    public List<Topping> getToppings() {
        return toppings;
    }

    public SandwichType getSandwichType() {
        return sandwichType;
    }

    public Size getSize() {
        return size;
    }

    @Override
    public double getPrice() {

        double price = 0.0;

        switch(size) {
            case HALF:
                price = 12.99;
                break;
            case FULL:
                price = 16.99;
                break;
            case GIANT:
                price = 19.99;
                break;
        }

        return price;
    }
}