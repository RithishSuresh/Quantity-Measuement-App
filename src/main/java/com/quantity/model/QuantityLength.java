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

    public double convertTo(LengthUnit targetUnit) {
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }
        return this.getBaseValue() / targetUnit.getConversionFactor();
    }

    public QuantityLength add(QuantityLength other) {
        return this.add(other, this.unit);
    }

    public QuantityLength add(QuantityLength other, LengthUnit targetUnit) {
        if (other == null || targetUnit == null) {
            throw new IllegalArgumentException("Arguments cannot be null");
        }
        double totalBaseValue = this.getBaseValue() + other.getBaseValue();
        double newValue = totalBaseValue / targetUnit.getConversionFactor();
        return new QuantityLength(newValue, targetUnit);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        QuantityLength that = (QuantityLength) obj;
        return Math.abs(this.getBaseValue() - that.getBaseValue()) < 0.0001;
    }

    @Override
    public int hashCode() {
        return Objects.hash(getBaseValue());
    }
}
