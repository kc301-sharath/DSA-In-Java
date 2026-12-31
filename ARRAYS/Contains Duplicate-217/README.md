# 217. Contains Duplicate

**LeetCode Problem:** [217. Contains Duplicate](https://leetcode.com/problems/contains-duplicate/)

## Problem Statement

Given an integer array `nums`, return `true` if any value appears at least twice in the array, and return `false` if every element is distinct.

## Example

**Example 1:**

```text
Input: nums = [1,2,3,1]
Output: true
Explanation: The element 1 appears twice.
```

**Example 2:**

```text
Input: nums = [1,2,3,4]
Output: false
Explanation: All elements are distinct.
```

## Approach: HashSet

1. Create a HashSet to store unique elements.
2. Traverse the array using an enhanced for loop.
3. Check whether the current element already exists in the HashSet using `contains()`.
4. If the element exists, return `true` because a duplicate is found.
5. Otherwise, add the element to the HashSet using `add()`.
6. If the loop finishes without finding duplicates, return `false`.

## Java Solution

```java
class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> hs = new HashSet<>();
        for (int n : nums) {
            if (hs.contains(n))
                return true;
            hs.add(n);
        }
        return false;
    }
}
```

## Complexity Analysis

- **Time Complexity:** O(n) – We traverse the array once. HashSet operations take O(1) average time.
- **Space Complexity:** O(n) – In the worst case, all elements are unique and stored in the HashSet.

## Key Learnings

- Understood how to use HashSet in Java.
- Learned to check duplicate elements efficiently.
- Practiced `contains()` and `add()` methods.
- Understood how HashSet stores unique elements.

**Concepts:** Arrays, HashSet, Iteration, Duplicate Detection.
