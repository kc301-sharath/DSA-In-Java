# LeetCode 27 – Remove Element

## Problem

Given an integer array `nums` and an integer `val`, remove all occurrences of `val` in-place and return the number of elements that are not equal to `val`.

The relative order of the remaining elements can be maintained.

## Approach: Two Pointers

- Use two pointers, `i` and `j`.
- `i` traverses the entire array and checks each element.
- `j` tracks the position where the next valid element should be placed.
- If `nums[i]` is not equal to `val`, place it at `nums[j]`.
- Increment both pointers after placing a valid element.
- Return `k`, which represents the count of elements that are not equal to `val`.

## Example

**Input:**

```text
nums = [3,2,2,3]
val = 3
```

**Output:**

```text
2
```

**Modified Array:**

```text
[2,2,_,_]
```

## Complexity Analysis

- **Time Complexity:** O(n) – The array is traversed once.
- **Space Complexity:** O(1) – The operation is performed in-place without using an additional array.

## Key Concepts Learned

- Two Pointers Technique
- In-place Array Modification
- Read Pointer and Write Pointer
- Maintaining a Count of Valid Elements

## LeetCode

[Remove Element – LeetCode 27](https://leetcode.com/problems/remove-element/)
