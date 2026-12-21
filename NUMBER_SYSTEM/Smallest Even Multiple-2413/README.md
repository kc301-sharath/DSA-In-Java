# Day 41 – Smallest Even Multiple

**LeetCode Problem:** 2413 – Smallest Even Multiple

**Difficulty:** Easy

**Language:** Java

## Problem Statement

Given a positive integer `n`, return the smallest positive integer that is a multiple of both 2 and `n`.

## Approach: Brute Force

1. Start a loop from `n` and continue until `2 * n`.
2. Check whether the current number is divisible by both 2 and `n`.
3. Use the modulo (`%`) operator to check divisibility.
4. If both conditions are true, return the current number.
5. Since we check numbers in ascending order, the first valid number is the smallest common multiple.

## Example

**Input:** `n = 5`

**Output:** `10`

**Explanation:**

- Multiples of 2: 2, 4, 6, 8, 10, ...
- Multiples of 5: 5, 10, 15, ...

The smallest common multiple is 10.

## Complexity Analysis

- **Time Complexity:** O(n) – In the worst case, the loop checks approximately n numbers.
- **Space Complexity:** O(1) – Only a constant amount of extra space is used.

## Key Learnings

- Understanding multiples and common multiples.
- Using the modulo operator to check divisibility.
- Combining conditions using the logical AND (`&&`) operator.
- Finding the smallest valid number using iteration.

## Status

Solved successfully on LeetCode using Java (Brute Force Approach).
