package com.pluralsight.model;

import com.pluralsight.interfaces.Priceable;

public abstract class Product implements Priceable {

    private String name;

    public Product(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public abstract double getPrice();
}
