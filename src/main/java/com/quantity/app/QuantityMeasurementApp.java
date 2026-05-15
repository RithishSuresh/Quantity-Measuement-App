package com.quantity.app;

import com.quantity.model.LengthUnit;
import com.quantity.model.QuantityLength;

public class QuantityMeasurementApp {
    public static void main(String[] args) {
        System.out.println("=== Quantity Measurement Application ===");
        
        try {
            QuantityLength inchToAdd = new QuantityLength(2.0, LengthUnit.INCHES);
            QuantityLength anotherInch = new QuantityLength(2.0, LengthUnit.INCHES);
            QuantityLength sum = inchToAdd.add(anotherInch);
            System.out.println("2 Inches + 2 Inches = 4 Inches: " + sum.equals(new QuantityLength(4.0, LengthUnit.INCHES)));

            QuantityLength foot = new QuantityLength(1.0, LengthUnit.FEET);
            QuantityLength twelveInches = new QuantityLength(12.0, LengthUnit.INCHES);
            QuantityLength sumInYards = foot.add(twelveInches, LengthUnit.YARDS);
            System.out.println("1 Foot + 12 Inches in Yards: " + sumInYards.convertTo(LengthUnit.YARDS));
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
