package com.quantity.app;

import com.quantity.model.Feet;

public class QuantityMeasurementApp {
    public static void main(String[] args) {
        System.out.println("=== Quantity Measurement Application ===");
        
        try {
            Feet feet1 = new Feet(0.0);
            Feet feet2 = new Feet(0.0);
            
            System.out.println("0 Feet == 0 Feet: " + feet1.equals(feet2));
            
            Feet feet3 = new Feet(1.0);
            Feet feet4 = new Feet(1.0);
            System.out.println("1 Foot == 1 Foot: " + feet3.equals(feet4));
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
