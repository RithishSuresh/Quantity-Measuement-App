package com.quantity.model;

import com.quantity.units.WeightUnit;
import java.util.Objects;

public class QuantityWeight {
    private final double value;
    private final WeightUnit unit;

    public QuantityWeight(double value, WeightUnit unit) {
        if (value < 0) {
            throw new IllegalArgumentException("Weight cannot be negative");
        }
        this.value = value;
        this.unit = unit;
    }

    public double getBaseValue() {
        return unit.convertToBaseUnit(value);
    }

    public double convertTo(WeightUnit targetUnit) {
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }
        return targetUnit.convertFromBaseUnit(this.getBaseValue());
    }

    public QuantityWeight add(QuantityWeight other) {
        return this.add(other, this.unit);
    }

    public QuantityWeight add(QuantityWeight other, WeightUnit targetUnit) {
        if (other == null || targetUnit == null) {
            throw new IllegalArgumentException("Arguments cannot be null");
        }
        double totalBaseValue = this.getBaseValue() + other.getBaseValue();
        double newValue = targetUnit.convertFromBaseUnit(totalBaseValue);
        return new QuantityWeight(newValue, targetUnit);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        QuantityWeight that = (QuantityWeight) obj;
        return Math.abs(this.getBaseValue() - that.getBaseValue()) < 0.001;
    }

    @Override
    public int hashCode() {
        return Objects.hash(getBaseValue());
    }
}
