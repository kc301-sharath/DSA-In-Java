# Day 34 – Sum of Unique Elements

**LeetCode Problem:** 1748 – Sum of Unique Elements  
**Difficulty:** Easy  
**Topic:** Array, HashMap, Frequency Counting

## Problem Statement

Given an integer array `nums`, return the sum of all elements that appear exactly once in the array.

## Example

**Input:**

```java
nums = [1, 2, 3, 2]
```

**Output:**

```java
4
```

**Explanation:**

- 1 appears once.
- 2 appears twice.
- 3 appears once.

Sum = 1 + 3 = 4.

## Approach: HashMap

1. Create a HashMap to store each element and its frequency.
2. Traverse the array and update the frequency using `getOrDefault()`.
3. Traverse the array again.
4. Check whether the frequency of each element is equal to 1.
5. If the frequency is 1, add that element to the sum.
6. Return the final sum.

## Java Concepts Used

- HashMap
- `containsKey()`
- `get()`
- `getOrDefault()`
- Enhanced for loop
- Frequency counting

## Complexity Analysis

- **Time Complexity:** O(n) average – Two traversals of the array.
- **Space Complexity:** O(n) – HashMap stores element frequencies.

## Key Learning

Learned how to use HashMap for frequency counting and identify elements that occur exactly once.

Also understood the difference between iterating through an array and iterating through `HashMap.keySet()`.

## Status

Solved Successfully ✅
