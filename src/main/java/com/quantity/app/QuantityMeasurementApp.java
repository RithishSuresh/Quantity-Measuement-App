package com.quantity.app;

import com.quantity.model.LengthUnit;
import com.quantity.model.QuantityLength;

public class QuantityMeasurementApp {
    public static void main(String[] args) {
        System.out.println("=== Quantity Measurement Application ===");
        
        try {
            QuantityLength feet1 = new QuantityLength(0.0, LengthUnit.FEET);
            QuantityLength feet2 = new QuantityLength(0.0, LengthUnit.FEET);
            System.out.println("0 Feet == 0 Feet: " + feet1.equals(feet2));
            
            QuantityLength inches1 = new QuantityLength(0.0, LengthUnit.INCHES);
            QuantityLength inches2 = new QuantityLength(0.0, LengthUnit.INCHES);
            System.out.println("0 Inches == 0 Inches: " + inches1.equals(inches2));

            QuantityLength feet3 = new QuantityLength(1.0, LengthUnit.FEET);
            QuantityLength inches3 = new QuantityLength(12.0, LengthUnit.INCHES);
            System.out.println("1 Foot == 12 Inches: " + feet3.equals(inches3));
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
