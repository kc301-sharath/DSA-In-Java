# Day 35 – Count the Digits That Divide a Number

**LeetCode Problem:** [2520 – Count the Digits That Divide a Number](https://leetcode.com/problems/count-the-digits-that-divide-a-number/)

**Difficulty:** Easy  
**Topic:** Basic Mathematics, Digit Extraction

## Problem Statement

Given an integer `num`, count how many digits in the number divide the original number evenly.

## Approach

1. Initialize `count = 0` to track the number of digits that divide the original number.
2. Store the original number in a separate variable `nums`.
3. Use a `while` loop to extract each digit.
4. Use `% 10` to extract the last digit.
5. Check whether the original number is divisible by the extracted digit.
6. If divisible, increment the counter.
7. Use `/ 10` to remove the last digit.
8. Return the final count.

## Example

**Input:** `num = 1248`

**Output:** `4`

**Explanation:** All four digits (1, 2, 4, 8) divide 1248 evenly.

## Complexity Analysis

- **Time Complexity:** O(d), where d is the number of digits.
- **Space Complexity:** O(1), as only a constant amount of extra space is used.

## Key Concepts Learned

- Digit extraction using `% 10`.
- Removing digits using `/ 10`.
- Checking divisibility using the modulus operator.
- Preserving the original number using a separate variable.

## Status

Solved Successfully ✅
