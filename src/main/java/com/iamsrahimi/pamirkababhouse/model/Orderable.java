package com.iamsrahimi.pamirkababhouse.model;

import java.math.BigDecimal;

/** A product that can be placed in an order. */
public interface Orderable {
    BigDecimal getPrice();
    String getDescription();
}
