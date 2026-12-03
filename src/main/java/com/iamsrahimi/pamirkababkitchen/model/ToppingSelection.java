package com.iamsrahimi.pamirkababkitchen.model;

import java.math.BigDecimal;

public class ToppingSelection {
    private final ToppingOption option;
    private final int quantity;

    public ToppingSelection(ToppingOption option, int quantity) {
        if (option == null) throw new IllegalArgumentException("Topping is required.");
        if (quantity < 1) throw new IllegalArgumentException("Quantity must be at least 1.");
        this.option = option;
        this.quantity = quantity;
    }

    public ToppingOption getOption() { return option; }

    public int getQuantity() { return quantity; }

    public BigDecimal getPrice(PlateSize size) {
        BigDecimal total = option.getFirstPortionPrice(size);
        if (quantity > 1) {
            BigDecimal additional = option.getAdditionalPortionPrice(size)
                    .multiply(BigDecimal.valueOf(quantity - 1));
            total = total.add(additional);
        }
        return total;
    }

    public String getDescription() {
        return option.getDisplayName() + " x" + quantity;
    }
}
