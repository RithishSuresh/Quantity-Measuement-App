package com.quantity.model;

import java.util.Objects;

public class QuantityLength {
    private final double value;
    private final LengthUnit unit;

    public QuantityLength(double value, LengthUnit unit) {
        if (value < 0) {
            throw new IllegalArgumentException("Length cannot be negative");
        }
        this.value = value;
        this.unit = unit;
    }

    public double getBaseValue() {
        return value * unit.getConversionFactor();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        QuantityLength that = (QuantityLength) obj;
        return Double.compare(that.getBaseValue(), this.getBaseValue()) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(getBaseValue());
    }
}
