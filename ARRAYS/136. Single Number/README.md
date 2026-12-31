# 136. Single Number

**LeetCode Problem:** [136. Single Number](https://leetcode.com/problems/single-number/)

## Problem Statement

Given a non-empty array of integers `nums`, every element appears twice except for one element that appears only once.

Find and return the element that appears only once.

You must implement a solution with linear runtime complexity and use only constant extra space for the optimal solution.

## Example

**Example 1:**

```text
Input: nums = [2,2,1]
Output: 1
```

**Example 2:**

```text
Input: nums = [4,1,2,1,2]
Output: 4
```

**Example 3:**

```text
Input: nums = [1]
Output: 1
```

## Approach: Nested Loops and XOR

1. Traverse the array using the outer loop.
2. Initialize a boolean variable `founddup` as `false` for each element.
3. Use an inner loop to compare the current element with every other element.
4. Check `i != j` to avoid comparing an element with itself.
5. Use the XOR operator (`^`) to check whether two numbers are equal.
   - If `nums[i] ^ nums[j] == 0`, both numbers are equal.
6. If a duplicate is found, update `founddup` to `true`.
7. If `founddup` remains `false`, return the current element because it appears only once.
8. Return `-1` if no unique element is found.

## Java Solution

```java
class Solution {
    public int singleNumber(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            boolean founddup = false;

            for (int j = 0; j < nums.length; j++) {
                if ((i != j) && (nums[i] ^ nums[j]) == 0) {
                    founddup = true;
                }
            }

            if (founddup == false) {
                return nums[i];
            }
        }

        if (nums.length == 1) {
            return nums[0];
        }

        return -1;
    }
}
```

## Complexity Analysis

Let `n` be the number of elements in the array.

- **Time Complexity:** O(n²) – Two nested loops compare each element with every other element.
- **Space Complexity:** O(1) – Only a boolean variable and loop variables are used. No additional data structure is required.

## Key Learnings

- Practiced nested loops.
- Learned how to compare array elements.
- Understood the use of boolean variables for tracking conditions.
- Learned that XOR of two equal numbers produces zero.
- Practiced finding an element that appears only once.

**Concepts:** Arrays, Nested Loops, Boolean Variables, Bitwise XOR.
