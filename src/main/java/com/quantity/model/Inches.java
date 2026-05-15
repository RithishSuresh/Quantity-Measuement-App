package com.quantity.model;

/**
 * Represents a length in Inches.
 * Implements value equality.
 */
public class Inches {
    private final double value;

    public Inches(double value) {
        if (value < 0) {
            throw new IllegalArgumentException("Length cannot be negative");
        }
        this.value = value;
    }

    public double getValue() {
        return value;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Inches inches = (Inches) obj;
        return Double.compare(inches.value, value) == 0;
    }

    @Override
    public int hashCode() {
        return Double.hashCode(value);
    }
}
