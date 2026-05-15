package com.quantity.model;

import com.quantity.interfaces.IMeasurable;
import java.util.Objects;

public class Quantity<U extends IMeasurable> {
    private final double value;
    private final U unit;

    public Quantity(double value, U unit) {
        if (value < 0) {
            throw new IllegalArgumentException("Value cannot be negative");
        }
        if (unit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        this.value = value;
        this.unit = unit;
    }

    public double getBaseValue() {
        return unit.convertToBaseUnit(value);
    }

    public double convertTo(U targetUnit) {
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }
        return targetUnit.convertFromBaseUnit(this.getBaseValue());
    }

    public Quantity<U> add(Quantity<U> other) {
        return this.add(other, this.unit);
    }

    public Quantity<U> add(Quantity<U> other, U targetUnit) {
        if (other == null || targetUnit == null) {
            throw new IllegalArgumentException("Arguments cannot be null");
        }
        double totalBaseValue = this.getBaseValue() + other.getBaseValue();
        double newValue = targetUnit.convertFromBaseUnit(totalBaseValue);
        return new Quantity<>(newValue, targetUnit);
    }

    public Quantity<U> subtract(Quantity<U> other) {
        return this.subtract(other, this.unit);
    }

    public Quantity<U> subtract(Quantity<U> other, U targetUnit) {
        if (other == null || targetUnit == null) {
            throw new IllegalArgumentException("Arguments cannot be null");
        }
        double totalBaseValue = this.getBaseValue() - other.getBaseValue();
        double newValue = targetUnit.convertFromBaseUnit(totalBaseValue);
        return new Quantity<>(newValue, targetUnit);
    }

    public double divide(Quantity<U> other) {
        if (other == null) {
            throw new IllegalArgumentException("Arguments cannot be null");
        }
        if (other.getBaseValue() == 0.0) {
            throw new ArithmeticException("Cannot divide by zero quantity");
        }
        return this.getBaseValue() / other.getBaseValue();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Quantity<?> that = (Quantity<?>) obj;
        
        if (!this.unit.getClass().equals(that.unit.getClass())) {
            return false;
        }

        return Math.abs(this.getBaseValue() - that.getBaseValue()) < 0.001;
    }

    @Override
    public int hashCode() {
        return Objects.hash(getBaseValue(), unit.getClass());
    }
}
