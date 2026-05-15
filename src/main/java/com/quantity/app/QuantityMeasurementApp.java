package com.quantity.app;

import com.quantity.units.LengthUnit;
import com.quantity.units.WeightUnit;
import com.quantity.units.VolumeUnit;
import com.quantity.model.Quantity;

public class QuantityMeasurementApp {
    public static void main(String[] args) {
        System.out.println("=== Quantity Measurement Application ===");
        
        try {
            Quantity<LengthUnit> foot = new Quantity<>(1.0, LengthUnit.FEET);
            Quantity<LengthUnit> twelveInches = new Quantity<>(12.0, LengthUnit.INCHES);
            System.out.println("1 Foot + 12 Inches in Yards: " + foot.add(twelveInches, LengthUnit.YARDS).convertTo(LengthUnit.YARDS));
            
            Quantity<WeightUnit> kg = new Quantity<>(1.0, WeightUnit.KILOGRAM);
            Quantity<WeightUnit> grams = new Quantity<>(1000.0, WeightUnit.GRAM);
            System.out.println("1 KG == 1000 Grams: " + kg.equals(grams));

            Quantity<VolumeUnit> litre = new Quantity<>(1.0, VolumeUnit.LITRE);
            Quantity<VolumeUnit> ml = new Quantity<>(1000.0, VolumeUnit.MILLILITRE);
            System.out.println("1 Litre == 1000 ML: " + litre.equals(ml));
            
            Quantity<VolumeUnit> g1 = new Quantity<>(1.0, VolumeUnit.GALLON);
            System.out.println("1 Gallon in Litres: " + g1.convertTo(VolumeUnit.LITRE));

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
