# Day 48 – Find the Maximum Achievable Number

**LeetCode Problem:** 2769 – Find the Maximum Achievable Number

**Difficulty:** Easy

**Topic:** Math

## Problem Statement

Given two integers `num` and `t`, find the maximum achievable value of `num` after exactly `t` moves.

In each move, both the original number and the target can be adjusted by 1.

## Approach: Mathematical Formula

To maximize the achievable number, we use:

\[
Maximum = num + 2 \times t
\]

Each move contributes 2 to the maximum achievable value.

## Java Solution

```java
class Solution {
    public int theMaximumAchievableX(int num, int t) {
        num = num + 2 * t;
        return num;
    }
}
```

## Example

**Input:**

```text
num = 4
t = 1
```

**Calculation:**

```text
Maximum = 4 + (2 * 1)
        = 6
```

**Output:**

```text
6
```

## Complexity Analysis

- **Time Complexity:** O(1) – Only one mathematical calculation is performed.
- **Space Complexity:** O(1) – No additional data structures are used.

## Key Learning

- Mathematical problem-solving.
- Understanding maximum achievable values.
- Using formulas instead of unnecessary loops.
- Optimizing code to achieve constant time complexity.

**Day 48 Completed!**
