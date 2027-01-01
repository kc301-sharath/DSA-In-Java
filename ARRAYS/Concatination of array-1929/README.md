# 1929. Concatenation of Array

**Difficulty:** Easy  
**Topic:** Array  
**Language:** Java

## Problem Statement

Given an integer array `nums` of length `n`, create an array `ans` of length `2n` such that:

- `ans[i] = nums[i]`
- `ans[i + n] = nums[i]`

In simple words, concatenate the original array with itself.

## Example

**Input:**

```text
nums = [1, 2, 1]
```

**Output:**

```text
[1, 2, 1, 1, 2, 1]
```

## Approach: Two Loops

1. Create a new array `ans` with twice the length of the input array.
2. Use the first `for` loop to copy all elements from `nums` into `ans`.
3. Initialize a variable `k = 0`.
4. Use the second `for` loop starting from index `n` to copy the elements again.
5. Increment `k` after every iteration.
6. Return the resulting array.

## Complexity Analysis

- **Time Complexity:** O(n) – Both loops iterate n times.
- **Space Complexity:** O(n) – A new array of size 2n is created.

## Key Learning

- Creating arrays dynamically using `nums.length`.
- Accessing and copying array elements using loops.
- Understanding array indexing.
- Concatenating an array with itself.
