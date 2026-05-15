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

    private double performOperation(Quantity<U> other, ArithmeticOperation operation) {
        if (other == null) {
            throw new IllegalArgumentException("Arguments cannot be null");
        }
        double value1 = this.getBaseValue();
        double value2 = other.getBaseValue();

        switch (operation) {
            case ADD:
                return value1 + value2;
            case SUBTRACT:
                return value1 - value2;
            case DIVIDE:
                if (value2 == 0.0) {
                    throw new ArithmeticException("Cannot divide by zero quantity");
                }
                return value1 / value2;
            default:
                throw new UnsupportedOperationException("Operation not supported");
        }
    }

    public Quantity<U> add(Quantity<U> other) {
        return this.add(other, this.unit);
    }

    public Quantity<U> add(Quantity<U> other, U targetUnit) {
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }
        double result = performOperation(other, ArithmeticOperation.ADD);
        return new Quantity<>(targetUnit.convertFromBaseUnit(result), targetUnit);
    }

    public Quantity<U> subtract(Quantity<U> other) {
        return this.subtract(other, this.unit);
    }

    public Quantity<U> subtract(Quantity<U> other, U targetUnit) {
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }
        double result = performOperation(other, ArithmeticOperation.SUBTRACT);
        return new Quantity<>(targetUnit.convertFromBaseUnit(result), targetUnit);
    }

    public double divide(Quantity<U> other) {
        return performOperation(other, ArithmeticOperation.DIVIDE);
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
