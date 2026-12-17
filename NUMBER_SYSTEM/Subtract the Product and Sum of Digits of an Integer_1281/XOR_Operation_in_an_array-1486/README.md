# Day 36 – LeetCode 1486: XOR Operation in an Array

## Problem

Given two integers `n` and `start`, create an array where:

`nums[i] = start + 2 * i`

Return the bitwise XOR of all elements in the array.

## Example

**Input:**

```text
n = 5, start = 0
```

**Output:**

```text
8
```

**Explanation:**

Generated array: `[0, 2, 4, 6, 8]`

XOR operation:
`0 ^ 2 ^ 4 ^ 6 ^ 8 = 8`

## Approach: Array + XOR

1. Create an integer array of size `n`.
2. Use a loop to generate each element using `start + 2 * i`.
3. Initialize the result with the first array element.
4. Traverse the remaining elements.
5. Apply the XOR operator (`^`) to calculate the final result.
6. Return the result.

## Complexity Analysis

- **Time Complexity:** O(n) – Two loops traverse the array.
- **Space Complexity:** O(n) – An additional array of size `n` is created.

## Concepts Learned

- Array initialization
- Array traversal
- For loops
- Bitwise XOR operator (`^`)
- XOR accumulation

## LeetCode

[1486 – XOR Operation in an Array](https://leetcode.com/problems/xor-operation-in-an-array/)

**Status:** Solved ✅
