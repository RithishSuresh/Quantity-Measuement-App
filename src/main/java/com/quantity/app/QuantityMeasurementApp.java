package com.quantity.app;

import com.quantity.units.LengthUnit;
import com.quantity.units.WeightUnit;
import com.quantity.model.Quantity;

public class QuantityMeasurementApp {
    public static void main(String[] args) {
        System.out.println("=== Quantity Measurement Application ===");
        
        try {
            Quantity<LengthUnit> foot = new Quantity<>(1.0, LengthUnit.FEET);
            Quantity<LengthUnit> twelveInches = new Quantity<>(12.0, LengthUnit.INCHES);
            Quantity<LengthUnit> sumInYards = foot.add(twelveInches, LengthUnit.YARDS);
            System.out.println("1 Foot + 12 Inches in Yards: " + sumInYards.convertTo(LengthUnit.YARDS));
            
            Quantity<WeightUnit> kg = new Quantity<>(1.0, WeightUnit.KILOGRAM);
            Quantity<WeightUnit> grams = new Quantity<>(1000.0, WeightUnit.GRAM);
            System.out.println("1 KG == 1000 Grams: " + kg.equals(grams));

            Quantity<WeightUnit> g1 = new Quantity<>(500.0, WeightUnit.GRAM);
            Quantity<WeightUnit> g2 = new Quantity<>(500.0, WeightUnit.GRAM);
            System.out.println("500 Grams + 500 Grams in KG: " + g1.add(g2, WeightUnit.KILOGRAM).convertTo(WeightUnit.KILOGRAM));

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
