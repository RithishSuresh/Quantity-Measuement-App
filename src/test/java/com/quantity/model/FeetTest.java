package com.quantity.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FeetTest {

    @Test
    public void given0FeetAnd0Feet_ShouldReturnEqual() {
        Feet feet1 = new Feet(0.0);
        Feet feet2 = new Feet(0.0);
        assertEquals(feet1, feet2);
    }

    @Test
    public void given0FeetAndNull_ShouldReturnNotEqual() {
        Feet feet1 = new Feet(0.0);
        assertNotEquals(feet1, null);
    }

    @Test
    public void givenSameReference_ShouldReturnEqual() {
        Feet feet = new Feet(0.0);
        assertEquals(feet, feet);
    }

    @Test
    public void givenDifferentTypes_ShouldReturnNotEqual() {
        Feet feet = new Feet(0.0);
        assertNotEquals(feet, new Object());
    }

    @Test
    public void givenNegativeValue_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> new Feet(-1.0));
    }
}
