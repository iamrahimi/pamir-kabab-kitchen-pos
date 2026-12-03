package com.iamsrahimi.pamirkababkitchen.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private final List<Orderable> items = new ArrayList<>();

    public void addItem(Orderable item) { if (item != null) items.add(item); }

    public List<Orderable> getItems() { return new ArrayList<>(items); }

    public boolean isEmpty() { return items.isEmpty(); }

    public void clear() { items.clear(); }

    public void removeItem(int index) { items.remove(index); }

    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (Orderable item : items) total = total.add(item.getPrice());
        return total;
    }

    public boolean hasKababPlate() {
        for (Orderable item : items) if (item instanceof KababPlate) return true;
        return false;
    }
}
