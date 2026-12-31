# 1920. Build Array from Permutation

**LeetCode Problem:** [1920. Build Array from Permutation](https://leetcode.com/problems/build-array-from-permutation/)

## Problem Statement

Given a zero-based permutation array `nums` (0-indexed), build an array `ans` of the same length where:

`ans[i] = nums[nums[i]]`

Return the resulting array.

## Example

**Example 1:**

```text
Input: nums = [0,2,1,5,3,4]
Output: [0,1,2,4,5,3]
```

**Example 2:**

```text
Input: nums = [5,0,1,2,3,4]
Output: [4,5,0,1,2,3]
```

## Approach: In-place Encoding Using Modulo and Division

1. Find the length of the array and store it in `n`.
2. Traverse the array using a loop.
3. Update each element using the formula:

   `nums[i] = nums[i] + (nums[nums[i]] * n) % n`

4. The original value and the new value are encoded in the same array.
5. Traverse the array again.
6. Divide each element by `n` to extract the new value.
7. Return the modified array.

This approach stores both the original and updated values in the same array without requiring an additional array.

## Java Solution

```java
class Solution {
    public int[] buildArray(int[] nums) {
        int[] ans = new int[nums.length];
        int n = nums.length;

        for (int i = 0; i < nums.length; i++) {
            nums[i] = nums[i] + (nums[nums[i]] * n) % n;
            nums[i] = nums[i] % n;
        }

        for (int j = 0; j < nums.length; j++) {
            nums[j] = nums[j] / n;
        }

        return nums;
    }
}
```

## Complexity Analysis

Let `n` be the length of the array.

- **Time Complexity:** O(n) – Two loops traverse the array.
- **Space Complexity:** O(1) auxiliary space – The transformation is performed in the original array without using another array for the result.

## Key Learnings

- Practiced array manipulation.
- Learned in-place array modification.
- Understood how modulo (`%`) works.
- Practiced integer division (`/`).
- Learned how to encode two values in a single array element.
- Understood how to reduce auxiliary space complexity.

**Concepts:** Arrays, In-place Algorithm, Modulo, Integer Division, Space Optimization.
