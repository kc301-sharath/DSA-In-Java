# Day 34 – Subtract the Product and Sum of Digits of an Integer

**LeetCode Problem:** [1281 – Subtract the Product and Sum of Digits of an Integer](https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer/)

**Difficulty:** Easy

## Problem Statement

Given an integer `n`, find the difference between the product of its digits and the sum of its digits.

## Approach: Digit Extraction Using While Loop

1. Initialize `sum = 0` to calculate the sum of digits.
2. Initialize `product = 1` to calculate the product of digits.
3. Use a while loop until `n` becomes 0.
4. Extract the last digit using the modulo operator (`n % 10`).
5. Remove the last digit using integer division (`n / 10`).
6. Multiply the extracted digit with the product.
7. Add the extracted digit to the sum.
8. Finally, return `product - sum`.

## Example

**Input:** `n = 234`

- Product = 2 × 3 × 4 = 24
- Sum = 2 + 3 + 4 = 9
- Difference = 24 − 9 = 15

**Output:** `15`

## Complexity Analysis

- **Time Complexity:** O(log n) – Each iteration processes one digit.
- **Space Complexity:** O(1) – Uses only a constant amount of extra space.

## Concepts Learned

- While loop
- Modulo operator (`%`)
- Integer division (`/`)
- Digit extraction
- Calculating sum and product

## Status

✅ Successfully Solved

**Day 34 DSA Practice Completed!**
