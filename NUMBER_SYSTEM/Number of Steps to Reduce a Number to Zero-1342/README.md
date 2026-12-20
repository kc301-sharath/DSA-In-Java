# Day 40 – Number of Steps to Reduce a Number to Zero

**LeetCode Problem:** 1342 – Number of Steps to Reduce a Number to Zero

**Difficulty:** Easy

**Topic:** Math, While Loop, If-Else

## Problem Statement

Given a non-negative integer `num`, return the number of steps required to reduce it to zero.

In each step:

- If the number is even, divide it by 2.
- If the number is odd, subtract 1 from it.

## Approach: Using While Loop

1. Initialize a counter variable `count1` to 0.
2. Use a `while` loop that runs until `num` becomes zero.
3. Check whether the number is even using `num % 2 == 0`.
4. If even, divide the number by 2.
5. Otherwise, subtract 1 from the number.
6. Increment the counter after every operation.
7. Return the counter.

## Example

**Input:** `num = 14`

**Operations:**

```text
14 → 7 → 6 → 3 → 2 → 1 → 0
```

**Output:** `6`

## Complexity Analysis

- **Time Complexity:** O(log n) – The number is repeatedly reduced, with at most logarithmically many steps.
- **Space Complexity:** O(1) – Only a constant amount of extra memory is used.

## Key Learnings

- Practiced using a while loop.
- Applied even and odd number checking.
- Used if-else conditions to perform different operations.
- Learned to count repeated operations until a condition becomes false.

**Status:** Solved Successfully ✅
