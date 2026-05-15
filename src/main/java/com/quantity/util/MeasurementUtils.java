package com.quantity.util;

import com.quantity.model.Feet;
import com.quantity.model.Inches;

public class MeasurementUtils {

    /**
     * Compares Feet and Inches for equality.
     * 1 Foot = 12 Inches.
     */
    public static boolean compare(Feet feet, Inches inches) {
        if (feet == null || inches == null) return false;
        return Double.compare(feet.getValue() * 12.0, inches.getValue()) == 0;
    }

    public static boolean compare(Inches inches, Feet feet) {
        return compare(feet, inches);
    }
}
