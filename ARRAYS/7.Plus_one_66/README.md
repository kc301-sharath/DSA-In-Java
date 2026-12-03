# LeetCode 66 – Plus One

## Problem

Given an array of digits representing a non-negative integer, increment the integer by one and return the resulting array of digits.

The digits are stored from most significant to least significant, and the number does not contain leading zeros.

## Example 1

**Input:** `digits = [1,2,3]`

**Output:** `[1,2,4]`

**Explanation:** The array represents 123. After adding 1, the result is 124.

## Example 2

**Input:** `digits = [1,2,9]`

**Output:** `[1,3,0]`

**Explanation:** Adding 1 to the last digit causes a carry to the previous digit.

## Example 3

**Input:** `digits = [9,9,9]`

**Output:** `[1,0,0,0]`

**Explanation:** All digits are 9, so a new array with one additional element is required.

## Approach: Right-to-Left Traversal

1. Traverse the array from right to left.
2. If the current digit is less than 9, increment it by one and return the array.
3. If the current digit is 9, change it to 0 and continue the loop to propagate the carry.
4. If all digits are 9, create a new array of size `digits.length + 1`.
5. Set the first element of the new array to 1 and return it.

## Complexity Analysis

- **Time Complexity:** O(n) – In the worst case, all digits are 9 and the entire array is traversed.
- **Space Complexity:** O(n) – A new array is created only when all digits are 9. Otherwise, the operation uses O(1) auxiliary space.

## Key Concepts Learned

- Array traversal
- Carry propagation
- In-place array modification
- Handling edge cases
- Creating a new array when additional space is required

## LeetCode

[LeetCode 66 – Plus One](https://leetcode.com/problems/plus-one/)
