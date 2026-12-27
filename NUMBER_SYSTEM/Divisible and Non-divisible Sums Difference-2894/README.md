# Day 45 – Divisible and Non-divisible Sums Difference

**LeetCode:** 2894  
**Difficulty:** Easy  
**Language:** Java  
**Topic:** Loops, Conditional Statements, Modulus Operator

## Problem Description

Given two integers `n` and `m`, calculate the difference between:

- `num1`: Sum of integers from 1 to n that are not divisible by m.
- `num2`: Sum of integers from 1 to n that are divisible by m.

Return `num1 - num2`.

## Approach

1. Initialize two variables, `sum1` and `sum2`, to zero.
2. Use a for loop from 1 to n.
3. Check whether the current number is divisible by m using the modulus operator (`%`).
4. If it is not divisible, add it to `sum1`.
5. Otherwise, add it to `sum2`.
6. Return the difference `sum1 - sum2`.

## Example

**Input:**

- n = 10
- m = 3

**Calculation:**

- Not divisible by 3: 1 + 2 + 4 + 5 + 7 + 8 + 10 = 37
- Divisible by 3: 3 + 6 + 9 = 18

**Output:** 19

## Complexity Analysis

- **Time Complexity:** O(n) – The loop iterates from 1 to n.
- **Space Complexity:** O(1) – Only two extra variables are used.

## Key Learnings

- Using for loops to iterate through a range.
- Applying if-else conditions.
- Understanding the modulus operator (`%`) to check divisibility.
- Maintaining separate sums based on conditions.
