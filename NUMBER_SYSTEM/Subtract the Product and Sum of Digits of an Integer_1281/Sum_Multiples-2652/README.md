# Day 38 – Sum Multiples

**LeetCode Problem:** 2652 – Sum Multiples  
**Difficulty:** Easy  
**Topic:** Loops, If-Else, Modulus Operator

## Problem Statement

Given an integer `n`, calculate the sum of all integers from `1` to `n` that are divisible by `3`, `5`, or `7`.

## Example 1

**Input:**

```text
n = 7
```

**Output:**

```text
21
```

**Explanation:**
Numbers divisible by 3, 5, or 7 are 3, 5, 6, and 7.

Sum = 3 + 5 + 6 + 7 = 21.

## Example 2

**Input:**

```text
n = 10
```

**Output:**

```text
40
```

## Approach: Brute Force

1. Initialize a variable `sum = 0`.
2. Iterate through all numbers from 1 to n using a for loop.
3. Check whether each number is divisible by 3, 5, or 7 using the modulus operator (`%`).
4. If any condition is true, add that number to the sum.
5. Return the final sum.

## Complexity Analysis

- **Time Complexity:** O(n) – Iterates through all numbers from 1 to n.
- **Space Complexity:** O(1) – Uses only a constant amount of extra space.

## Concepts Learned

- For loop
- If condition
- Modulus operator (`%`)
- Logical OR operator (`||`)
- Accumulator variable (`sum`)

## Status

- [x] Solved successfully in Java.
- [x] Tested with sample inputs.
