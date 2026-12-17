# Day 37 – Maximum Product of Two Elements in an Array

**LeetCode Problem:** 1464 – Maximum Product of Two Elements in an Array

**Difficulty:** Easy

**Topic:** Array, Traversal

## Problem Description

Given an integer array `nums`, choose two different indices `i` and `j`.

Return the maximum value of:

`(nums[i] - 1) * (nums[j] - 1)`

## Approach: Two Traversals

1. Initialize `max1` and `max2` to 0.
2. Traverse the array once to find the largest element and store its index in `index1`.
3. Traverse the array again to find the second-largest element, making sure its index is different from `index1`.
4. Calculate the product using the two selected elements.
5. Return the maximum product.

## Example

**Input:**

```text
nums = [3, 4, 5, 2]
```

**Output:**

```text
12
```

**Explanation:**

- Largest element = 5
- Second-largest element = 4
- Maximum product = (5 - 1) \* (4 - 1) = 12

## Complexity Analysis

- **Time Complexity:** O(n) – The array is traversed twice, which is still linear time.
- **Space Complexity:** O(1) – Only a constant number of variables are used.

## Key Learning

- Finding the largest and second-largest elements in an array.
- Using indices to select two different elements.
- Handling duplicate maximum values.
- Understanding linear time complexity.

**Day 37 Progress:** Successfully solved using two array traversals.
