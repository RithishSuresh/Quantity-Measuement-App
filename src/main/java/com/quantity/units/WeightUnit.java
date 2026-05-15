package com.quantity.units;

import com.quantity.interfaces.IMeasurable;

public enum WeightUnit implements IMeasurable {
    KILOGRAM(1000.0),
    GRAM(1.0),
    POUND(453.592);

    private final double conversionFactor;

    WeightUnit(double conversionFactor) {
        this.conversionFactor = conversionFactor;
    }

    @Override
    public double convertToBaseUnit(double value) {
        return value * this.conversionFactor;
    }

    @Override
    public double convertFromBaseUnit(double baseValue) {
        return baseValue / this.conversionFactor;
    }
}
