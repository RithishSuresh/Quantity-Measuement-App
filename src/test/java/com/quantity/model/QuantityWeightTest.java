package com.quantity.model;

import com.quantity.units.WeightUnit;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityWeightTest {

    @Test
    public void given1KilogramAnd1000Grams_ShouldReturnEqual() {
        QuantityWeight kg = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight grams = new QuantityWeight(1000.0, WeightUnit.GRAM);
        assertEquals(kg, grams);
    }

    @Test
    public void given1PoundAnd453Grams_ShouldReturnEqual() {
        QuantityWeight pound = new QuantityWeight(1.0, WeightUnit.POUND);
        QuantityWeight grams = new QuantityWeight(453.592, WeightUnit.GRAM);
        assertEquals(pound, grams);
    }

    @Test
    public void given1Kilogram_WhenConvertedToGrams_ShouldReturn1000() {
        QuantityWeight kg = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        assertEquals(1000.0, kg.convertTo(WeightUnit.GRAM), 0.001);
    }

    @Test
    public void given500GramsAnd500Grams_WhenAdded_ShouldReturn1Kilogram() {
        QuantityWeight gram1 = new QuantityWeight(500.0, WeightUnit.GRAM);
        QuantityWeight gram2 = new QuantityWeight(500.0, WeightUnit.GRAM);
        QuantityWeight expected = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        assertEquals(expected, gram1.add(gram2, WeightUnit.KILOGRAM));
    }
}
