package com.quantity.app;

import com.quantity.units.LengthUnit;
import com.quantity.units.WeightUnit;
import com.quantity.units.VolumeUnit;
import com.quantity.model.Quantity;

public class QuantityMeasurementApp {
    public static void main(String[] args) {
        System.out.println("=== Quantity Measurement Application ===");
        
        try {
            Quantity<LengthUnit> twoFeet = new Quantity<>(2.0, LengthUnit.FEET);
            Quantity<LengthUnit> oneFoot = new Quantity<>(1.0, LengthUnit.FEET);
            System.out.println("2 Feet - 1 Foot (in Feet): " + twoFeet.subtract(oneFoot).convertTo(LengthUnit.FEET));
            System.out.println("2 Feet / 1 Foot: " + twoFeet.divide(oneFoot));
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
