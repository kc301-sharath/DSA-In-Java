# LeetCode 1: Two Sum

**Problem Number:** 1  
**Difficulty:** Easy  
**Topic:** Array  
**Approach:** Brute Force

## Problem Description

Given an array of integers `nums` and an integer `target`, return the indices of the two numbers such that they add up to the target.

You cannot use the same element twice.

## Example 1

**Input:**

```text
nums = [2, 7, 11, 15]
target = 9
```

**Output:**

```text
[0, 1]
```

**Explanation:**

The sum of `nums[0]` and `nums[1]` is 2 + 7 = 9, which equals the target. Therefore, the answer is `[0, 1]`.

## Example 2

**Input:**

```text
nums = [3, 2, 4]
target = 6
```

**Output:**

```text
[1, 2]
```

**Explanation:**

The sum of `nums[1]` and `nums[2]` is 2 + 4 = 6.

## Approach: Brute Force

1. Use the first loop to select an element from the array.
2. Use the second loop to select another element, starting from `i + 1`.
3. Calculate the sum of both elements.
4. Check whether their sum equals the target.
5. If the condition is satisfied, return the indices of both elements.
6. If no matching pair is found, return an empty array.

## Complexity Analysis

- **Time Complexity: O(n²)**

  Two nested loops are used to check all possible pairs of elements in the array.

- **Space Complexity: O(1)**

  No additional data structures are used. The returned array is excluded from auxiliary space complexity.

## Key Learning

- Array traversal using nested loops.
- Working with array indices.
- Finding pairs of elements.
- Using conditional statements.
- Returning multiple indices using an integer array.

## Approach Used

Brute Force Approach (Nested Loops)
