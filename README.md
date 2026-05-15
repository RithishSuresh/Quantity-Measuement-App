# Quantity Measurement Application

## UC1 - Feet Measurement Equality
- **Objective**: Compare two feet values for equality.
- **Concepts Used**: Core Java, OOP, Value Equality.
- **Branch**: `uc1-feet-measurement-equality`

## UC2 - Feet and Inches Equality
- **Objective**: Add separate Feet and Inches classes with static comparison.
- **Concepts Used**: Core Java, OOP.
- **Branch**: `uc2-feet-inches-equality`

## UC3 - Generic QuantityLength Class
- **Objective**: Replace duplicated Feet/Inches logic and implement DRY principle.
- **Concepts Used**: Core Java, Enums, DRY.
- **Branch**: `uc3-generic-quantity-class`

## UC4 - Add Yards and Centimeters
- **Objective**: Add Yards and Centimeters to length units.
- **Concepts Used**: Enum Expansion.
- **Branch**: `uc4-yards-centimeters-support`

## UC5 - Unit Conversion
- **Objective**: Add convert() functionality.
- **Concepts Used**: Centralized logic, Enum factors.
- **Branch**: `uc5-unit-conversion`

## UC6 - Addition of Length Units
- **Objective**: Add two QuantityLength objects.
- **Concepts Used**: Immutable objects, Base Unit Addition.
- **Branch**: `uc6-addition-length-units`

## UC7 - Addition with Explicit Target Unit
- **Objective**: Allow specifying target unit.
- **Concepts Used**: Method Overloading, Immutability.
- **Branch**: `uc7-addition-target-unit`

## UC8 - Standalone LengthUnit Enum
- **Objective**: Move LengthUnit to standalone file, delegate conversion logic.
- **Concepts Used**: Encapsulation, Delegation.
- **Branch**: `uc8-standalone-unit-enum`

## UC9 - Weight Measurement
- **Objective**: Create WeightUnit and QuantityWeight class.
- **Concepts Used**: Enums, Equality, Addition.
- **Branch**: `uc9-weight-measurement`

## UC10 - Generic Quantity Class
- **Objective**: Create IMeasurable interface and generic Quantity<U> class.
- **Concepts Used**: Interfaces, Generics, Type Safety.
- **Branch**: `uc10-generic-quantity-interface`

## UC11 - Volume Measurement
- **Objective**: Create VolumeUnit enum and reuse generic Quantity.
- **Concepts Used**: Code Reuse, Enums.
- **Branch**: `uc11-volume-measurement`

## UC12 - Subtraction and Division
- **Objective**: Add subtract() and divide() methods to Quantity.
- **Concepts Used**: Mathematical operations, Exception Handling.
- **Branch**: `uc12-subtraction-division`

## UC13 - Centralized Arithmetic Logic
- **Objective**: Refactor duplicated arithmetic logic using an enum and helper method.
- **Concepts Used**: Code Refactoring, DRY principle, Enums.
- **Branch**: `uc13-centralized-arithmetic-logic`
- **Sample Output**:
  ```
  === Quantity Measurement Application ===
  2 Feet - 1 Foot (in Feet): 1.0
  2 Feet / 1 Foot: 2.0
  ```