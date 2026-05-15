package com.quantity.util;

import com.quantity.model.Feet;
import com.quantity.model.Inches;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MeasurementUtilsTest {

    @Test
    public void given0FeetAnd0Inches_ShouldReturnEqual() {
        Feet feet = new Feet(0.0);
        Inches inches = new Inches(0.0);
        assertTrue(MeasurementUtils.compare(feet, inches));
    }

    @Test
    public void given1FootAnd1Inches_ShouldReturnNotEqual() {
        Feet feet = new Feet(1.0);
        Inches inches = new Inches(1.0);
        assertFalse(MeasurementUtils.compare(feet, inches));
    }

    @Test
    public void given1FootAnd12Inches_ShouldReturnEqual() {
        Feet feet = new Feet(1.0);
        Inches inches = new Inches(12.0);
        assertTrue(MeasurementUtils.compare(feet, inches));
    }

    @Test
    public void given12InchesAnd1Foot_ShouldReturnEqual() {
        Inches inches = new Inches(12.0);
        Feet feet = new Feet(1.0);
        assertTrue(MeasurementUtils.compare(inches, feet));
    }
}
