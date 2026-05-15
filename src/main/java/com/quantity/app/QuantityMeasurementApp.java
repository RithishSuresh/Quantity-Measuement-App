package com.quantity.app;

import com.quantity.units.LengthUnit;
import com.quantity.units.WeightUnit;
import com.quantity.model.QuantityLength;
import com.quantity.model.QuantityWeight;

public class QuantityMeasurementApp {
    public static void main(String[] args) {
        System.out.println("=== Quantity Measurement Application ===");
        
        try {
            // Length Demo
            QuantityLength foot = new QuantityLength(1.0, LengthUnit.FEET);
            QuantityLength twelveInches = new QuantityLength(12.0, LengthUnit.INCHES);
            QuantityLength sumInYards = foot.add(twelveInches, LengthUnit.YARDS);
            System.out.println("1 Foot + 12 Inches in Yards: " + sumInYards.convertTo(LengthUnit.YARDS));
            
            // Weight Demo
            QuantityWeight kg = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
            QuantityWeight grams = new QuantityWeight(1000.0, WeightUnit.GRAM);
            System.out.println("1 KG == 1000 Grams: " + kg.equals(grams));

            QuantityWeight g1 = new QuantityWeight(500.0, WeightUnit.GRAM);
            QuantityWeight g2 = new QuantityWeight(500.0, WeightUnit.GRAM);
            System.out.println("500 Grams + 500 Grams in KG: " + g1.add(g2, WeightUnit.KILOGRAM).convertTo(WeightUnit.KILOGRAM));

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
