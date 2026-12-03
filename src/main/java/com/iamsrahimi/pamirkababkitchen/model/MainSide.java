package com.iamsrahimi.pamirkababkitchen.model;

import java.math.BigDecimal;

public class MainSide implements Orderable {
    private final SideType type;

    public MainSide(SideType type) { this.type = type; }

    public SideType getType() { return type; }

    @Override public BigDecimal getPrice() { return new BigDecimal("1.50"); }
    @Override public String getDescription() { return type.getDisplayName(); }
}
