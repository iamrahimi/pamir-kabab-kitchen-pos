package com.iamsrahimi.pamirkababkitchen.model;

import java.math.BigDecimal;

public enum ToppingOption {
    EXTRA_CHICKEN("Chicken kabab", ToppingCategory.MEAT),
    EXTRA_BEEF("Beef kabab", ToppingCategory.MEAT),
    EXTRA_LAMB("Lamb kabab", ToppingCategory.MEAT),
    EXTRA_CHAPLI("Chapli kabab", ToppingCategory.MEAT),
    FETA_CHEESE("Feta cheese", ToppingCategory.PREMIUM),
    PANEER("Paneer", ToppingCategory.PREMIUM),
    GRILLED_HALLOUMI("Grilled halloumi", ToppingCategory.PREMIUM),
    MOZZARELLA("Mozzarella", ToppingCategory.PREMIUM),
    TOMATO("Tomato", ToppingCategory.REGULAR),
    CUCUMBER("Cucumber", ToppingCategory.REGULAR),
    LETTUCE("Lettuce", ToppingCategory.REGULAR),
    RED_ONION("Red onion", ToppingCategory.REGULAR),
    PICKLED_CARROT("Pickled carrot", ToppingCategory.REGULAR),
    CABBAGE("Cabbage", ToppingCategory.REGULAR),
    GREEN_CHUTNEY("Green chutney", ToppingCategory.CONDIMENT),
    YOGURT_SAUCE("Garlic yogurt sauce", ToppingCategory.CONDIMENT),
    TOMATO_CHUTNEY("Tomato chutney", ToppingCategory.CONDIMENT);

    private final String displayName;
    private final ToppingCategory category;

    ToppingOption(String displayName, ToppingCategory category) {
        this.displayName = displayName;
        this.category = category;
    }

    public String getDisplayName() { return displayName; }

    public ToppingCategory getCategory() { return category; }

    public BigDecimal getFirstPortionPrice(PlateSize size) {
        if (category == ToppingCategory.MEAT) return size.getMeatToppingPrice();
        if (category == ToppingCategory.PREMIUM) return premiumPrice(size);
        return BigDecimal.ZERO;
    }

    /** The rubric's extra meat or extra cheese price for each portion after the first. */
    public BigDecimal getAdditionalPortionPrice(PlateSize size) {
        if (category == ToppingCategory.MEAT) return size.getExtraMeatPrice();
        if (category == ToppingCategory.PREMIUM) return extraCheesePrice(size);
        return BigDecimal.ZERO;
    }

    private BigDecimal premiumPrice(PlateSize size) {
        switch (size) {
            case SMALL: return new BigDecimal("0.75");
            case MEDIUM: return new BigDecimal("1.50");
            case LARGE: return new BigDecimal("2.25");
            default: throw new IllegalArgumentException("Unknown plate size");
        }
    }

    private BigDecimal extraCheesePrice(PlateSize size) {
        switch (size) {
            case SMALL: return new BigDecimal("0.30");
            case MEDIUM: return new BigDecimal("0.60");
            case LARGE: return new BigDecimal("0.90");
            default: throw new IllegalArgumentException("Unknown plate size");
        }
    }
}
