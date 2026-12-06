# Day 28 – Number of Good Pairs

**LeetCode Problem:** [1512 – Number of Good Pairs](https://leetcode.com/problems/number-of-good-pairs/)

**Difficulty:** Easy

## Problem Description

Given an array of integers `nums`, return the number of good pairs.

A pair `(i, j)` is considered a good pair if:

- `nums[i] == nums[j]`
- `i < j`

## Approach: Brute Force (Nested Loops)

I solved this problem using two nested loops.

1. Initialize a variable `count = 0` to store the number of good pairs.
2. Use the outer loop to select each element of the array.
3. Use the inner loop starting from `i + 1` to compare the selected element with the elements that come after it.
4. Check whether `nums[i] == nums[j]`.
5. If both elements are equal, increment `count`.
6. Return `count` after completing the loops.

## Example

**Input:**
`nums = [1, 2, 3, 1, 1, 3]`

**Good pairs:**

- (0, 3)
- (0, 4)
- (3, 4)
- (2, 5)

**Output:** `4`

## Complexity Analysis

- **Time Complexity:** O(n²) – Two nested loops are used to compare pairs of elements.
- **Space Complexity:** O(1) – Only one extra variable (`count`) is used.

## Concepts Learned

- Array traversal
- Nested loops
- Pair comparison
- Boundary conditions
- Brute force approach

## Learning Outcome

Learned how to identify and count matching pairs using nested loops. Also understood how starting the inner loop from `i + 1` avoids comparing an element with itself and prevents counting the same pair twice.

## Future Improvement

Explore the HashMap approach to solve the same problem with better average time complexity.
