package com.iamsrahimi.pamirkababhouse.model;

public enum ToppingCategory {
    MEAT("Extra kabab meat"),
    PREMIUM("Premium toppings"),
    REGULAR("Regular toppings"),
    CONDIMENT("Condiments");

    private final String displayName;

    ToppingCategory(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }
}
