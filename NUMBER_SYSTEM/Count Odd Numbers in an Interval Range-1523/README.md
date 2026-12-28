# Day 46 – Count Odd Numbers in an Interval Range

**LeetCode Problem:** [1523. Count Odd Numbers in an Interval Range](https://leetcode.com/problems/count-odd-numbers-in-an-interval-range/)

**Difficulty:** Easy

## Problem Statement

Given two non-negative integers `low` and `high`, return the number of odd numbers between `low` and `high` (inclusive).

## Approach: Mathematical Formula

Instead of checking every number using a loop, we can solve the problem using a mathematical formula.

**Formula:**

```java
(high + 1) / 2 - low / 2
```

### Explanation

1. `(high + 1) / 2` calculates the number of odd integers from 0 to high.
2. `low / 2` calculates the number of odd integers before low.
3. Subtracting these values gives the number of odd integers in the given range.

## Example

**Input:**

```text
low = 3, high = 7
```

**Calculation:**

```text
(7 + 1) / 2 - 3 / 2
= 4 - 1
= 3
```

**Output:**

```text
3
```

## Complexity Analysis

- **Time Complexity:** O(1) – Uses a constant number of arithmetic operations.
- **Space Complexity:** O(1) – No additional data structures are required.

## Key Learning

- Understanding the modulo operator for identifying odd numbers.
- Learning mathematical optimization.
- Understanding Time Limit Exceeded (TLE).
- Improving a loop-based solution from O(n) to O(1).

**Day 46 Status:** Completed ✅
