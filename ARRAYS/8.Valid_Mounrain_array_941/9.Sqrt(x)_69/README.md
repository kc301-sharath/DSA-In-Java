# Day 27 – Sqrt(x)

**LeetCode Problem:** 69 – Sqrt(x)  
**Difficulty:** Easy  
**Topic:** Math, Newton's Method (Newton-Raphson Method)  
**Language:** Java

## Problem Description

Given a non-negative integer `x`, return the square root of `x`, rounded down to the nearest integer.

Built-in exponent functions and operators are not allowed.

## Approach: Newton's Method

Newton's Method is a numerical technique used to find an approximate root of an equation.

Instead of searching through all possible values, we repeatedly improve our current estimate of the square root.

### Algorithm

1. Initialize `y` with the value of `x`.
2. Check whether `y * y` is greater than `x`.
3. If the condition is true, calculate a better estimate using:

   `y = (y + x / y) / 2`

4. Repeat the process until `y * y` is less than or equal to `x`.
5. Return `y` as an integer.

### Example

**Input:** `x = 8`

| Iteration | Old y |           New y |
| --------- | ----: | --------------: |
| 1         |     8 |               4 |
| 2         |     4 |               3 |
| 3         |     3 |               2 |
| 4         |     2 | Loop terminates |

**Output:** `2`

Note: Java integer division removes the fractional part during each calculation.

## Complexity Analysis

- **Time Complexity:** O(log x) – The estimate converges rapidly towards the square root.
- **Space Complexity:** O(1) – Only a constant amount of extra memory is used.

## Key Concepts Learned

- Newton-Raphson Method
- Integer division in Java
- Using `long` to handle larger intermediate values
- Iterative approximation
- While loop and termination condition

## Important Observation

Unlike Binary Search, Newton's Method does not maintain a search range. It improves the current estimate in every iteration until the stopping condition is satisfied.
