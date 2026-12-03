package com.iamsrahimi.pamirkababkitchen.model;

import java.math.BigDecimal;

public enum DrinkSize {
    SMALL("Small", "2.00"), MEDIUM("Medium", "2.50"), LARGE("Large", "3.00");

    private final String displayName;
    private final BigDecimal price;
    DrinkSize(String displayName, String price) {
        this.displayName = displayName;
        this.price = new BigDecimal(price);
    }
    public String getDisplayName() { return displayName; }
    public BigDecimal getPrice() { return price; }
}
