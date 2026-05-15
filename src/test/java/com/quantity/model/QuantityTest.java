package com.quantity.model;

import com.quantity.units.LengthUnit;
import com.quantity.units.WeightUnit;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityTest {

    // Length Tests
    @Test
    public void given1FootAnd12Inches_ShouldReturnEqual() {
        Quantity<LengthUnit> feet = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> inches = new Quantity<>(12.0, LengthUnit.INCHES);
        assertEquals(feet, inches);
    }

    @Test
    public void given1YardAnd36Inches_ShouldReturnEqual() {
        Quantity<LengthUnit> yard = new Quantity<>(1.0, LengthUnit.YARDS);
        Quantity<LengthUnit> inches = new Quantity<>(36.0, LengthUnit.INCHES);
        assertEquals(yard, inches);
    }

    @Test
    public void given2InchesAnd5Centimeters_ShouldReturnEqual() {
        Quantity<LengthUnit> inches = new Quantity<>(2.0, LengthUnit.INCHES);
        Quantity<LengthUnit> centimeters = new Quantity<>(5.0, LengthUnit.CENTIMETERS);
        assertEquals(inches, centimeters);
    }

    // Weight Tests
    @Test
    public void given1KilogramAnd1000Grams_ShouldReturnEqual() {
        Quantity<WeightUnit> kg = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> grams = new Quantity<>(1000.0, WeightUnit.GRAM);
        assertEquals(kg, grams);
    }

    // Cross-Category
    @Test
    public void given1FootAnd1Kilogram_ShouldReturnNotEqual() {
        Quantity<LengthUnit> foot = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<WeightUnit> kg = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        assertNotEquals(foot, kg);
    }
}
