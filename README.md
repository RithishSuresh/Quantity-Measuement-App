# Quantity Measurement Application

## UC1 - Feet Measurement Equality
- **Objective**: Compare two feet values for equality.
- **Concepts Used**: Core Java, OOP, Value Equality.
- **Branch**: `uc1-feet-measurement-equality`
- **Sample Output**:
  ```
  === Quantity Measurement Application ===
  0 Feet == 0 Feet: true
  1 Foot == 1 Foot: true
  ```

## UC2 - Feet and Inches Equality
- **Objective**: Add separate Feet and Inches classes with static comparison.
- **Concepts Used**: Core Java, OOP.
- **Branch**: `uc2-feet-inches-equality`
- **Sample Output**:
  ```
  === Quantity Measurement Application ===
  0 Feet == 0 Feet: true
  0 Inches == 0 Inches: true
  1 Foot == 12 Inches: true
  ```

## UC3 - Generic QuantityLength Class
- **Objective**: Replace duplicated Feet/Inches logic and implement DRY principle.
- **Concepts Used**: Core Java, Enums, DRY.
- **Branch**: `uc3-generic-quantity-class`
- **Sample Output**:
  ```
  === Quantity Measurement Application ===
  0 Feet == 0 Feet: true
  0 Inches == 0 Inches: true
  1 Foot == 12 Inches: true
  ```

## UC4 - Add Yards and Centimeters
- **Objective**: Add Yards and Centimeters to length units.
- **Concepts Used**: Enum Expansion.
- **Branch**: `uc4-yards-centimeters-support`
- **Sample Output**:
  ```
  === Quantity Measurement Application ===
  1 Yard == 3 Feet: true
  2 Inches == 5 Centimeters: true
  ```

## UC5 - Unit Conversion
- **Objective**: Add convert() functionality.
- **Concepts Used**: Centralized logic, Enum factors.
- **Branch**: `uc5-unit-conversion`
- **Sample Output**:
  ```
  === Quantity Measurement Application ===
  1 Yard == 3 Feet: true
  2 Inches == 5 Centimeters: true
  2 Feet in Inches is: 24.0
  ```

## UC6 - Addition of Length Units
- **Objective**: Add two QuantityLength objects.
- **Concepts Used**: Immutable objects, Base Unit Addition.
- **Branch**: `uc6-addition-length-units`
- **Sample Output**:
  ```
  === Quantity Measurement Application ===
  2 Inches + 2 Inches = 4 Inches: true
  ```

## UC7 - Addition with Explicit Target Unit
- **Objective**: Allow specifying target unit.
- **Concepts Used**: Method Overloading, Immutability.
- **Branch**: `uc7-addition-target-unit`
- **Sample Output**:
  ```
  === Quantity Measurement Application ===
  1 Foot + 12 Inches in Yards: 0.6666666666666666
  ```