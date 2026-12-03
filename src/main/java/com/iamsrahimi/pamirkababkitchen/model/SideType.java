package com.iamsrahimi.pamirkababkitchen.model;

public enum SideType {
    AFGHAN_FRIES("Afghan fries"), BOLANI("Bolani");

    private final String displayName;

    SideType(String displayName) { this.displayName = displayName; }

    public String getDisplayName() { return displayName; }
}
