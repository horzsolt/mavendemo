package com.example.product;

public class Pen implements Product {

    @Override
    public String getName() {
        return "Pen";
    }

    @Override
    public double getPrice() {
        return 0.80;
    }
}
