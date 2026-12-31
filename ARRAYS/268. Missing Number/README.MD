# 268. Missing Number

**LeetCode Problem:** [268. Missing Number](https://leetcode.com/problems/missing-number/)

## Problem Statement

Given an array `nums` containing `n` distinct numbers in the range `[0, n]`, return the only number in the range that is missing from the array.

## Example

**Example 1:**

```text
Input: nums = [3,0,1]
Output: 2
Explanation: Numbers in the range [0,3] are 0, 1, 2, 3.
Number 2 is missing.
```

**Example 2:**

```text
Input: nums = [0,1]
Output: 2
```

**Example 3:**

```text
Input: nums = [9,6,4,2,3,5,7,0,1]
Output: 8
```

## Approach: Array and Bitwise XOR

1. Create an additional array `arr` of the same length as `nums`.
2. Initialize `isum` and `csum` to zero.
3. Store the index values from `0` to `n-1` in the additional array.
4. Traverse both arrays using a loop.
5. Compare corresponding elements using the XOR operator.
6. If both elements are equal, perform XOR with the corresponding element and update `isum`.
7. Return `isum`.

## Java Solution

```java
class Solution {
    public int missingNumber(int[] nums) {
        int[] arr = new int[nums.length];
        int isum = 0;
        int csum = 0;
        int n = nums.length;

        for (int i = 0; i < nums.length; i++) {
            arr[i] = i;
        }

        for (int i = 0; i < n; i++) {
            if ((arr[i] ^ nums[i]) == 0) {
                isum = isum ^ nums[i];
            }
        }

        return isum;
    }
}
```

## Complexity Analysis

Let `n` be the number of elements in the array.

- **Time Complexity:** O(n) – Two separate loops traverse the array.
- **Space Complexity:** O(n) – An additional array of size n is created.

## Key Learnings

- Practiced array initialization.
- Learned how to store index values in an additional array.
- Practiced bitwise XOR (`^`).
- Understood how to compare corresponding array elements.
- Practiced using multiple variables to track calculations.

**Concepts:** Arrays, Bitwise XOR, Array Traversal, Initialization.
