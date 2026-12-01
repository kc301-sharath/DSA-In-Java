# LeetCode 88 – Merge Sorted Array

## Problem Statement

Given two integer arrays `nums1` and `nums2`, both sorted in non-decreasing order, merge `nums2` into `nums1` as one sorted array.

- `nums1` has a size of `m + n`, where the first `m` elements are valid.
- `nums2` has `n` elements.
- The merged array must be stored directly in `nums1`.

## Approach: Three Pointers (Two-Pointer Technique)

1. Initialize three pointers:
   - `i = m - 1`: Points to the last valid element of `nums1`.
   - `j = n - 1`: Points to the last element of `nums2`.
   - `k = m + n - 1`: Points to the last available position in `nums1`.

2. Compare the elements at `nums1[i]` and `nums2[j]`.

3. Place the larger element at `nums1[k]`.

4. Decrease the pointer corresponding to the selected element.

5. Decrease `k` after every insertion.

6. Continue until all elements of `nums2` are merged into `nums1`.

## Example

**Input:**

```text
nums1 = [1,2,3,0,0,0]
m = 3
nums2 = [2,5,6]
n = 3
```

**Output:**

```text
[1,2,2,3,5,6]
```

## Complexity Analysis

- **Time Complexity:** O(m + n) – Each element is processed at most once.
- **Space Complexity:** O(1) – Merging is performed in-place without using an additional array.

## Key Concepts Learned

- Two Pointers / Three Pointers
- Merging Sorted Arrays
- In-place Array Modification
- Traversing Arrays from Right to Left
