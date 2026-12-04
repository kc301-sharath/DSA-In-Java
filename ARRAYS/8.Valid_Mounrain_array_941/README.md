# Day 26 – Valid Mountain Array

**LeetCode Problem:** 941 – Valid Mountain Array  
**Difficulty:** Easy  
**Topic:** Arrays, Boolean Variables, Two-Pointer Traversal  
**Language:** Java

## Problem Description

Given an array of integers, determine whether it is a valid mountain array.

A valid mountain array must satisfy these conditions:

1. The array must contain at least 3 elements.
2. Elements must strictly increase before reaching the peak.
3. Elements must strictly decrease after reaching the peak.
4. Equal adjacent elements are not allowed.
5. Increasing must happen before decreasing.

## Approach: Single Loop with Boolean Variables

I solved this problem using a single `for` loop and two boolean variables.

- `inc`: Tracks whether the increasing part has occurred.
- `dec`: Tracks whether the decreasing part has started.
- `j`: Used to compare adjacent elements.

### Logic

1. Check whether the array contains at least 3 elements.
2. Traverse the array and compare adjacent elements.
3. If the current element is greater than the previous element:
   - Check whether decreasing has already started.
   - If yes, return `false`.
   - Otherwise, mark `inc = true`.
4. If the current element is smaller than the previous element:
   - Check whether the increasing part has occurred.
   - If not, return `false`.
   - Otherwise, mark `dec = true`.
5. If two adjacent elements are equal, return `false`.
6. After completing the loop, return true only if both increasing and decreasing parts exist.

## Example

**Input:**

```text
arr = [1, 3, 5, 4, 2]
```

**Comparisons:**

| Comparison | Increasing | Decreasing |
| ---------- | ---------- | ---------- |
| 1 < 3      | true       | false      |
| 3 < 5      | true       | false      |
| 5 > 4      | true       | true       |
| 4 > 2      | true       | true       |

**Output:**

```text
true
```

## Complexity Analysis

- **Time Complexity:** O(n) – The array is traversed once.
- **Space Complexity:** O(1) – Only a fixed number of variables are used.

## Key Learnings

- Understanding strictly increasing and decreasing sequences.
- Using boolean variables to track algorithm states.
- Comparing adjacent array elements.
- Managing pointer movement inside a loop.
- Handling boundary conditions and invalid cases.
- Understanding when to return immediately and when to continue iteration.

## What I Practised

Implemented the solution independently using a single-loop approach and boolean state management.
