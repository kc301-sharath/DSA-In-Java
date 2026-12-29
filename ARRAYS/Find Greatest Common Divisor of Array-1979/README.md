# Day 47 – Find Greatest Common Divisor of Array

**LeetCode Problem:** 1979 – Find Greatest Common Divisor of Array

**Difficulty:** Easy

## Problem Statement

Given an integer array `nums`, find the greatest common divisor (GCD) of the smallest and largest numbers in the array.

## Example

**Input:**

```text
nums = [2, 5, 6, 9, 10]
```

**Output:**

```text
2
```

**Explanation:**

- Smallest number = 2
- Largest number = 10
- GCD of 2 and 10 = 2

## Approach

1. Initialize `min` and `max` with the first array element.
2. Traverse the array using an enhanced for loop.
3. Find the smallest and largest elements.
4. Apply the Euclidean algorithm using the modulo operator to calculate GCD.
5. Return the GCD when the second number becomes zero.

## Concepts Learned

- Arrays
- Enhanced for loop
- Minimum and maximum element
- While loop
- Modulo operator
- Euclidean algorithm

## Complexity Analysis

- **Time Complexity:** O(n + log M)
- **Space Complexity:** O(1)

Where `n` is the array length and `M` is the maximum element.

## Status

- [x] Problem solved
- [x] Code tested
- [x] Complexity analysed
