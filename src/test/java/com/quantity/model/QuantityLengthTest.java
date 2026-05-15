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
    public void given0InchesAnd0Inches_ShouldReturnEqual() {
        QuantityLength inches1 = new QuantityLength(0.0, LengthUnit.INCHES);
        QuantityLength inches2 = new QuantityLength(0.0, LengthUnit.INCHES);
        assertEquals(inches1, inches2);
    }

    @Test
    public void given0FeetAnd0Inches_ShouldReturnEqual() {
        QuantityLength feet = new QuantityLength(0.0, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(0.0, LengthUnit.INCHES);
        assertEquals(feet, inches);
    }

    @Test
    public void given1FootAnd12Inches_ShouldReturnEqual() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCHES);
        assertEquals(feet, inches);
    }

    @Test
    public void given12InchesAnd1Foot_ShouldReturnEqual() {
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCHES);
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        assertEquals(inches, feet);
    }

    @Test
    public void givenNegativeValue_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> new QuantityLength(-1.0, LengthUnit.FEET));
    }
}
