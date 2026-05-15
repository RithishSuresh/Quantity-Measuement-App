package com.quantity.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityLengthTest {

    @Test
    public void given0FeetAnd0Feet_ShouldReturnEqual() {
        QuantityLength feet1 = new QuantityLength(0.0, LengthUnit.FEET);
        QuantityLength feet2 = new QuantityLength(0.0, LengthUnit.FEET);
        assertEquals(feet1, feet2);
    }

    @Test
    public void given1FootAnd12Inches_ShouldReturnEqual() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCHES);
        assertEquals(feet, inches);
    }

    @Test
    public void given1YardAnd36Inches_ShouldReturnEqual() {
        QuantityLength yard = new QuantityLength(1.0, LengthUnit.YARDS);
        QuantityLength inches = new QuantityLength(36.0, LengthUnit.INCHES);
        assertEquals(yard, inches);
    }

    @Test
    public void given3FeetAnd1Yard_ShouldReturnEqual() {
        QuantityLength feet = new QuantityLength(3.0, LengthUnit.FEET);
        QuantityLength yard = new QuantityLength(1.0, LengthUnit.YARDS);
        assertEquals(feet, yard);
    }

    @Test
    public void given1YardAnd3Feet_ShouldReturnEqual() {
        QuantityLength yard = new QuantityLength(1.0, LengthUnit.YARDS);
        QuantityLength feet = new QuantityLength(3.0, LengthUnit.FEET);
        assertEquals(yard, feet);
    }

    @Test
    public void given2InchesAnd5Centimeters_ShouldReturnEqual() {
        QuantityLength inches = new QuantityLength(2.0, LengthUnit.INCHES);
        QuantityLength centimeters = new QuantityLength(5.0, LengthUnit.CENTIMETERS);
        assertEquals(inches, centimeters);
    }

    @Test
    public void givenNegativeValue_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> new QuantityLength(-1.0, LengthUnit.FEET));
    }

    @Test
    public void given1Foot_WhenConvertedToInches_ShouldReturn12() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        assertEquals(12.0, feet.convertTo(LengthUnit.INCHES), 0.0001);
    }

    @Test
    public void given1Yard_WhenConvertedToFeet_ShouldReturn3() {
        QuantityLength yard = new QuantityLength(1.0, LengthUnit.YARDS);
        assertEquals(3.0, yard.convertTo(LengthUnit.FEET), 0.0001);
    }

    @Test
    public void givenNullTargetUnit_WhenConverted_ShouldThrowException() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        assertThrows(IllegalArgumentException.class, () -> feet.convertTo(null));
    }
}
