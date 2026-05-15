package com.quantity.app;

import com.quantity.model.LengthUnit;
import com.quantity.model.QuantityLength;

public class QuantityMeasurementApp {
    public static void main(String[] args) {
        System.out.println("=== Quantity Measurement Application ===");
        
        try {
            QuantityLength yard = new QuantityLength(1.0, LengthUnit.YARDS);
            QuantityLength feet = new QuantityLength(3.0, LengthUnit.FEET);
            System.out.println("1 Yard == 3 Feet: " + yard.equals(feet));
            
            QuantityLength inches = new QuantityLength(2.0, LengthUnit.INCHES);
            QuantityLength cm = new QuantityLength(5.0, LengthUnit.CENTIMETERS);
            System.out.println("2 Inches == 5 Centimeters: " + inches.equals(cm));

            QuantityLength length = new QuantityLength(2.0, LengthUnit.FEET);
            System.out.println("2 Feet in Inches is: " + length.convertTo(LengthUnit.INCHES));

            QuantityLength inchToAdd = new QuantityLength(2.0, LengthUnit.INCHES);
            QuantityLength anotherInch = new QuantityLength(2.0, LengthUnit.INCHES);
            QuantityLength sum = inchToAdd.add(anotherInch);
            System.out.println("2 Inches + 2 Inches = 4 Inches: " + sum.equals(new QuantityLength(4.0, LengthUnit.INCHES)));
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
