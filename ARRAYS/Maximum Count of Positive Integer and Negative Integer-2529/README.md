# Day 42 – Maximum Count of Positive Integer and Negative Integer

**LeetCode Problem:** 2529  
**Difficulty:** Easy  
**Topic:** Arrays, Counting

## Problem Statement

Given an array of integers, return the maximum count between the number of positive integers and negative integers. Zero is neither positive nor negative.

## Approach: Counting

1. Initialize two counters: `pos` and `neg`.
2. Traverse the array using a for loop.
3. If an element is less than zero, increment `neg`.
4. If an element is greater than zero, increment `pos`.
5. Ignore zero.
6. Return the maximum of `pos` and `neg` using `Math.max()`.

## Complexity Analysis

- **Time Complexity:** O(n) – traversing the entire array.
- **Space Complexity:** O(1) – using a constant number of variables.

## Key Learnings

- Counting positive and negative elements.
- Handling zero separately.
- Using `Math.max()` to find the larger count.
- Understanding how sorted arrays can help optimize a solution using Binary Search.

## Optimization

An O(log n) solution is possible because the input array is sorted. Binary Search can find the boundaries of negative and positive elements without traversing the entire array.
