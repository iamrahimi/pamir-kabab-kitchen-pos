package com.iamsrahimi.pamirkababkitchen.model;

import java.math.BigDecimal;

public class Drink implements Orderable {
    private final DrinkSize size;
    private final String flavor;

    public Drink(DrinkSize size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    public DrinkSize getSize() { return size; }
    public String getFlavor() { return flavor; }

    @Override public BigDecimal getPrice() { return size.getPrice(); }
    @Override public String getDescription() {
        return size.getDisplayName() + " " + flavor;
    }
}
