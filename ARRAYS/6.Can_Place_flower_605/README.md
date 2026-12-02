# LeetCode 605 – Can Place Flowers

## Problem

Given an integer array `flowerbed` containing `0` and `1`, where:

- `0` represents an empty plot.
- `1` represents a plot that already contains a flower.

Flowers cannot be planted in adjacent plots.

Given an integer `n`, determine whether `n` new flowers can be planted without violating the no-adjacent-flowers rule.

## Approach: Greedy Algorithm

1. Traverse the flowerbed array using a loop.
2. Check the left and right neighbours of the current position.
3. Handle boundary positions using the ternary operator:
   - If the current index is the first index, consider the left neighbour as `0`.
   - If the current index is the last index, consider the right neighbour as `0`.
4. If the current position and both neighbours are empty, plant a flower.
5. Update the current position to `1` and increment the flower count.
6. After traversing the array, check whether the planted flower count is greater than or equal to `n`.

## Example

**Input:**

- `flowerbed = [1,0,0,0,1]`
- `n = 1`

**Output:** `true`

**Explanation:**

A flower can be planted at index `2`.

Updated flowerbed: `[1,0,1,0,1]`

One flower is successfully planted.

## Complexity Analysis

- **Time Complexity:** O(n) – The array is traversed once.
- **Space Complexity:** O(1) – Only a constant amount of extra space is used.

## Concepts Learned

- Arrays
- Greedy Algorithm
- Ternary Operator
- Boundary Conditions
- Array Traversal
