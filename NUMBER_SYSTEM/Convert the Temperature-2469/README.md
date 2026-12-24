# LeetCode 2469 – Convert the Temperature

## Problem

Convert a given Celsius temperature into Kelvin and Fahrenheit.

## Approach

1. Create an array of size 2.
2. Calculate Kelvin using `celsius + 273.15`.
3. Calculate Fahrenheit using `celsius * 1.80 + 32.00`.
4. Store Kelvin at index 0 and Fahrenheit at index 1.
5. Return the array.

## Complexity Analysis

- Time Complexity: O(1)
- Space Complexity: O(1)

## Concepts Used

- Java double data type
- Arrays
- Mathematical formulas
- Array indexing
