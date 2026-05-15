package com.quantity.model;

import com.quantity.units.LengthUnit;
import com.quantity.units.WeightUnit;
import com.quantity.units.VolumeUnit;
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

    // Weight Tests
    @Test
    public void given1KilogramAnd1000Grams_ShouldReturnEqual() {
        Quantity<WeightUnit> kg = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> grams = new Quantity<>(1000.0, WeightUnit.GRAM);
        assertEquals(kg, grams);
    }

    // Volume Tests
    @Test
    public void given1LitreAnd1000Millilitres_ShouldReturnEqual() {
        Quantity<VolumeUnit> litre = new Quantity<>(1.0, VolumeUnit.LITRE);
        Quantity<VolumeUnit> ml = new Quantity<>(1000.0, VolumeUnit.MILLILITRE);
        assertEquals(litre, ml);
    }

    @Test
    public void given1GallonAnd3785Millilitres_ShouldReturnEqual() {
        Quantity<VolumeUnit> gallon = new Quantity<>(1.0, VolumeUnit.GALLON);
        Quantity<VolumeUnit> ml = new Quantity<>(3785.41, VolumeUnit.MILLILITRE);
        assertEquals(gallon, ml);
    }

    @Test
    public void given1LitreAnd1Litre_WhenAdded_ShouldReturn2Litres() {
        Quantity<VolumeUnit> litre1 = new Quantity<>(1.0, VolumeUnit.LITRE);
        Quantity<VolumeUnit> litre2 = new Quantity<>(1.0, VolumeUnit.LITRE);
        Quantity<VolumeUnit> expected = new Quantity<>(2.0, VolumeUnit.LITRE);
        assertEquals(expected, litre1.add(litre2));
    }

    // Cross-Category
    @Test
    public void given1FootAnd1Kilogram_ShouldReturnNotEqual() {
        Quantity<LengthUnit> foot = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<WeightUnit> kg = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        assertNotEquals(foot, kg);
    }
}
