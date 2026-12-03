package com.iamsrahimi.pamirkababkitchen.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class KababPlate implements Orderable {
    private final PlateSize size;
    private final KababType type;
    private final List<ToppingSelection> toppings;
    private final String specialOption;

    public KababPlate(PlateSize size, KababType type,
                      List<ToppingSelection> toppings, String specialOption) {
        this.size = size;
        this.type = type;
        this.toppings = new ArrayList<>(toppings);
        this.specialOption = specialOption;
    }

    public PlateSize getSize() { return size; }
    public KababType getType() { return type; }
    public List<ToppingSelection> getToppings() { return new ArrayList<>(toppings); }
    public String getSpecialOption() { return specialOption; }

    @Override
    public BigDecimal getPrice() {
        BigDecimal total = size.getPlatePrice();
        for (ToppingSelection topping : toppings) total = total.add(topping.getPrice(size));
        return total;
    }

    @Override
    public String getDescription() {
        StringBuilder text = new StringBuilder();
        text.append(size.getDisplayName()).append(" ").append(type.getDisplayName()).append(" plate");
        if (toppings.isEmpty()) {
            text.append(" | toppings: none");
        } else {
            String toppingText = toppings.stream().map(ToppingSelection::getDescription)
                    .collect(Collectors.joining(", "));
            text.append(" | toppings: ").append(toppingText);
        }
        if (!specialOption.equals("Standard Afghan rice")) {
            text.append(" | special: ").append(specialOption);
        }
        return text.toString();
    }
}
