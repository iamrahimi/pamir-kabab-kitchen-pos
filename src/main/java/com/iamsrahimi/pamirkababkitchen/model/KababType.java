package com.iamsrahimi.pamirkababkitchen.model;

public enum KababType {
    CHICKEN("Chicken"),
    BEEF("Beef"),
    LAMB("Lamb"),
    CHAPLI("Chapli");

    private final String displayName;

    KababType(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }
}
