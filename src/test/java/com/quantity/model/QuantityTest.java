package com.quantity.model;

import com.quantity.units.LengthUnit;
import com.quantity.units.WeightUnit;
import com.quantity.units.VolumeUnit;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityTest {

    // ... existing tests
    @Test
    public void given1FootAnd12Inches_ShouldReturnEqual() {
        Quantity<LengthUnit> feet = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> inches = new Quantity<>(12.0, LengthUnit.INCHES);
        assertEquals(feet, inches);
    }

    @Test
    public void given1LitreAnd1Litre_WhenAdded_ShouldReturn2Litres() {
        Quantity<VolumeUnit> litre1 = new Quantity<>(1.0, VolumeUnit.LITRE);
        Quantity<VolumeUnit> litre2 = new Quantity<>(1.0, VolumeUnit.LITRE);
        Quantity<VolumeUnit> expected = new Quantity<>(2.0, VolumeUnit.LITRE);
        assertEquals(expected, litre1.add(litre2));
    }

    // Subtraction Tests
    @Test
    public void given1FootAnd2Inches_WhenSubtracted_ShouldReturn10InchesInFootUnit() {
        Quantity<LengthUnit> feet = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> inches = new Quantity<>(2.0, LengthUnit.INCHES);
        Quantity<LengthUnit> expected = new Quantity<>(10.0, LengthUnit.INCHES);
        assertEquals(expected, feet.subtract(inches));
    }

    // Division Tests
    @Test
    public void given2FeetAnd1Foot_WhenDivided_ShouldReturnScalar2() {
        Quantity<LengthUnit> feet1 = new Quantity<>(2.0, LengthUnit.FEET);
        Quantity<LengthUnit> feet2 = new Quantity<>(1.0, LengthUnit.FEET);
        assertEquals(2.0, feet1.divide(feet2), 0.001);
    }

    @Test
    public void given1FootAnd0Feet_WhenDivided_ShouldThrowArithmeticException() {
        Quantity<LengthUnit> foot = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> zero = new Quantity<>(0.0, LengthUnit.FEET);
        assertThrows(ArithmeticException.class, () -> foot.divide(zero));
    }
}
