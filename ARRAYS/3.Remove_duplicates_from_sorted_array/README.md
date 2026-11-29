# 26. Remove Duplicates from Sorted Array

**LeetCode Problem:** [26. Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/)

**Difficulty:** Easy

**Topics:** Array, Two Pointers

## Problem Description

Given an integer array `nums` sorted in non-decreasing order, remove the duplicates in-place so that each unique element appears only once.

The relative order of the elements should be maintained.

Return the number of unique elements `k`. The first `k` elements of the array must contain the unique elements.

## Examples

**Example 1:**

- Input: `nums = [1,1,2]`
- Output: `2`
- Modified Array: `[1,2,_]`

**Example 2:**

- Input: `nums = [0,0,1,1,1,2,2,3,3,4]`
- Output: `5`
- Modified Array: `[0,1,2,3,4,_,_,_,_,_]`

## Approach: Two Pointers

- Use two pointers to traverse and modify the original array.
- The first pointer tracks the position of the last unique element.
- The second pointer checks the remaining elements.
- Compare the current element with the last unique element.
- When a different element is found, move the first pointer forward and place the new unique element at that position.
- Return the total number of unique elements.

## Complexity Analysis

- **Time Complexity:** O(n) – The array is traversed once.
- **Space Complexity:** O(1) – The operation modifies the original array without using an additional array.

## Key Concepts Learned

- Two Pointers Technique
- In-place Array Modification
- Duplicate Detection in Sorted Arrays
- Index vs Count
