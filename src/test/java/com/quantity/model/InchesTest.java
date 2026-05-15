package com.quantity.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InchesTest {

    @Test
    public void given0InchesAnd0Inches_ShouldReturnEqual() {
        Inches inches1 = new Inches(0.0);
        Inches inches2 = new Inches(0.0);
        assertEquals(inches1, inches2);
    }

    @Test
    public void given0InchesAndNull_ShouldReturnNotEqual() {
        Inches inches1 = new Inches(0.0);
        assertNotEquals(inches1, null);
    }

    @Test
    public void givenSameReference_ShouldReturnEqual() {
        Inches inches = new Inches(0.0);
        assertEquals(inches, inches);
    }

    @Test
    public void givenDifferentTypes_ShouldReturnNotEqual() {
        Inches inches = new Inches(0.0);
        assertNotEquals(inches, new Object());
    }

    @Test
    public void givenNegativeValue_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> new Inches(-1.0));
    }
}
