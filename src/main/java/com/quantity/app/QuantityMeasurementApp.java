package com.quantity.app;

import com.quantity.model.Feet;
import com.quantity.model.Inches;
import com.quantity.util.MeasurementUtils;

public class QuantityMeasurementApp {
    public static void main(String[] args) {
        System.out.println("=== Quantity Measurement Application ===");
        
        try {
            Feet feet1 = new Feet(0.0);
            Feet feet2 = new Feet(0.0);
            System.out.println("0 Feet == 0 Feet: " + feet1.equals(feet2));
            
            Inches inches1 = new Inches(0.0);
            Inches inches2 = new Inches(0.0);
            System.out.println("0 Inches == 0 Inches: " + inches1.equals(inches2));

            Feet feet3 = new Feet(1.0);
            Inches inches3 = new Inches(12.0);
            System.out.println("1 Foot == 12 Inches: " + MeasurementUtils.compare(feet3, inches3));
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
