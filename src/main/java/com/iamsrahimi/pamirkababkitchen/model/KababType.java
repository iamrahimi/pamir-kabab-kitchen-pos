package com.iamsrahimi.pamirkababkitchen.model;

public enum KababType {
    CHICKEN("Chicken"),
    BEEF("Beef"),
    LAMB("Lamb");


    private final String displayName;

    KababType(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }
}
