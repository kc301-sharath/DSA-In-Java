# 704. Binary Search

**LeetCode Problem:** [704. Binary Search](https://leetcode.com/problems/binary-search/)

## Problem Statement

Given an array of integers `nums` sorted in ascending order and an integer `target`, write a function to search for `target` in `nums`.

If the target exists, return its index. Otherwise, return -1.

You must write an algorithm with O(log n) runtime complexity.

## Example

**Example 1:**

```text
Input: nums = [-1,0,3,5,9,12], target = 9
Output: 4
Explanation: 9 exists in nums and its index is 4.
```

**Example 2:**

```text
Input: nums = [-1,0,3,5,9,12], target = 2
Output: -1
Explanation: 2 does not exist in nums.
```

## Approach: Binary Search (Iterative)

1. Initialize `s = 0` as the starting index.
2. Initialize `e = nums.length - 1` as the ending index.
3. Use a `while` loop that runs while `s <= e`.
4. Calculate the middle index using:

   `mid = s + (e - s) / 2`

5. Compare `nums[mid]` with the target:
   - If `target == nums[mid]`, return `mid`.
   - If `target < nums[mid]`, search the left half by updating `e = mid - 1`.
   - Otherwise, search the right half by updating `s = mid + 1`.
6. If the loop finishes without finding the target, return -1.

## Java Solution

```java
class Solution {
    public int search(int[] nums, int target) {
        int s = 0;
        int e = nums.length - 1;

        while (s <= e) {
            int mid = s + (e - s) / 2;

            if (target == nums[mid]) {
                return mid;
            }
            else if (target < nums[mid]) {
                e = mid - 1;
            }
            else {
                s = mid + 1;
            }
        }

        return -1;
    }
}
```

## Complexity Analysis

Let `n` be the number of elements in the array.

- **Time Complexity:** O(log n) – Binary search eliminates half of the remaining search space in every iteration.
- **Space Complexity:** O(1) – Only three variables (`s`, `e`, and `mid`) are used.

## Key Learnings

- Understood the binary search algorithm.
- Learned how to calculate the middle index safely.
- Practiced updating the search boundaries.
- Understood how to eliminate half of the search space.
- Learned why binary search requires a sorted array.

**Concepts:** Arrays, Binary Search, Iteration, Search Space Reduction.
