# Day 43 – LeetCode 1051: Height Checker

## Problem

Given an array of student heights, count the number of positions where the current order differs from the expected ascending order.

## Approach: Copy + Sorting + Comparison

1. Create a new array named `expected` with the same length as the original array.
2. Copy all elements from `heights` into `expected` using a for loop.
3. Use `Arrays.sort(expected)` to sort the copied array in ascending order.
4. Traverse both arrays using a for loop.
5. Compare elements at the same index.
6. If `heights[j] != expected[j]`, increment the count.
7. Return the final count.

## Java Concepts Used

- Arrays
- Array traversal using for loops
- Conditional statements (`if`)
- Array copying
- Built-in sorting using `Arrays.sort()`

## Complexity Analysis

- **Time Complexity:** O(n log n)
- **Space Complexity:** O(n)

## Key Learning

Learned how to use `Arrays.sort()` and compare two arrays to identify mismatched positions.
