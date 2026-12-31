# 724. Find Pivot Index

**LeetCode Problem:** [724. Find Pivot Index](https://leetcode.com/problems/find-pivot-index/)

## Problem Statement

Given an array of integers `nums`, calculate the pivot index of this array.

The pivot index is the index where the sum of all the numbers strictly to the left is equal to the sum of all the numbers strictly to the right.

If the index is at the beginning, the left sum is 0. If the index is at the end, the right sum is 0.

Return the leftmost pivot index. If no such index exists, return -1.

## Example

**Example 1:**

```text
Input: nums = [1,7,3,6,5,6]
Output: 3

Explanation:
Left sum = 1 + 7 + 3 = 11
Right sum = 5 + 6 = 11
Pivot index = 3
```

**Example 2:**

```text
Input: nums = [1,2,3]
Output: -1
```

**Example 3:**

```text
Input: nums = [2,1,-1]
Output: 0
```

## Approach: Brute Force Using Nested Loops

1. Traverse the array using the outer loop. Each index is considered as a possible pivot index.
2. Initialize two variables, `lsum` and `rsum`, to zero.
3. Use the first inner loop to calculate the sum of elements on the left side of the current index.
4. Use the second inner loop to calculate the sum of elements on the right side of the current index.
5. Compare both sums.
6. If `lsum == rsum`, return the current index.
7. If no pivot index is found, return -1.

## Java Solution

```java
class Solution {
    public int pivotIndex(int[] nums) {

        for (int i = 0; i < nums.length; i++) {
            int lsum = 0;
            int rsum = 0;

            for (int j = 0; j < i; j++) {
                lsum += nums[j];
            }

            for (int j = i + 1; j < nums.length; j++) {
                rsum += nums[j];
            }

            if (lsum == rsum) {
                return i;
            }
        }

        return -1;
    }
}
```

## Complexity Analysis

Let `n` be the length of the array.

- **Time Complexity:** O(n²) – For every possible pivot index, two inner loops calculate the left and right sums.
- **Space Complexity:** O(1) – Only two variables are used to calculate the sums.

## Key Learnings

- Practiced nested loops.
- Learned how to calculate left and right sums.
- Understood the pivot index concept.
- Practiced comparing two calculated sums.
- Learned how to handle boundary conditions when the pivot is at the beginning or end.

**Concepts:** Arrays, Nested Loops, Left Sum, Right Sum, Brute Force.
