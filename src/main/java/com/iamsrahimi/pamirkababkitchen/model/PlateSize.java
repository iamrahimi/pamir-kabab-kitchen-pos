package com.iamsrahimi.pamirkababkitchen.model;

import java.math.BigDecimal;

public enum PlateSize {
    SMALL("Small", "3.50", "1.00", "0.50"),
    MEDIUM("Medium", "7.50", "2.00", "1.00"),
    LARGE("Large", "9.50", "3.00", "1.50");

    private final String displayName;
    private final BigDecimal platePrice;
    private final BigDecimal meatToppingPrice;
    private final BigDecimal extraMeatPrice;

    PlateSize(String displayName, String platePrice, String meatToppingPrice, String extraMeatPrice) {
        this.displayName = displayName;
        this.platePrice = new BigDecimal(platePrice);
        this.meatToppingPrice = new BigDecimal(meatToppingPrice);
        this.extraMeatPrice = new BigDecimal(extraMeatPrice);
    }

    public String getDisplayName() { return displayName; }
    public BigDecimal getPlatePrice() { return platePrice; }
    public BigDecimal getMeatToppingPrice() { return meatToppingPrice; }
    public BigDecimal getExtraMeatPrice() { return extraMeatPrice; }
}
