# 1295. Find Numbers with Even Number of Digits

**LeetCode Problem:** [1295. Find Numbers with Even Number of Digits](https://leetcode.com/problems/find-numbers-with-even-number-of-digits/)

## Problem Statement

Given an array `nums` of integers, return how many of them contain an even number of digits.

## Example

**Example 1:**

```text
Input: nums = [12,345,2,6,7896]
Output: 2

Explanation:
12 contains 2 digits (even).
345 contains 3 digits (odd).
2 contains 1 digit (odd).
6 contains 1 digit (odd).
7896 contains 4 digits (even).

Total even-digit numbers = 2.
```

**Example 2:**

```text
Input: nums = [555,901,482,1771]
Output: 1
```

## Approach: Digit Counting Using While Loop

1. Initialize `j = 0` to count numbers having an even number of digits.
2. Traverse the array using a `for` loop.
3. Initialize `count = 0` for each number.
4. Store the current array element in a temporary variable `num`.
5. Use a `while` loop with the condition `num > 0`.
6. Increment `count` for every digit.
7. Remove the last digit using integer division (`num = num / 10`).
8. Check whether `count % 2 == 0`.
9. If the condition is true, increment `j`.
10. Return `j`.

## Java Solution

```java
class Solution {
    public int findNumbers(int[] nums) {
        int j = 0;
        int rem = 0;

        for (int i = 0; i < nums.length; i++) {
            int count = 0;
            int num = nums[i];

            while (num > 0) {
                count++;
                rem = num % 10;
                num = num / 10;
            }

            if (count % 2 == 0) {
                j++;
            }
        }

        return j;
    }
}
```

## Complexity Analysis

Let:

- `n` = Number of elements in the array.
- `d` = Maximum number of digits in an element.

- **Time Complexity:** O(n × d) – Each number is traversed digit by digit.
- **Space Complexity:** O(1) – Only a constant number of variables are used.

## Key Learnings

- Practiced array traversal.
- Learned how to count digits using a while loop.
- Understood the modulo operator (`%`) for extracting the last digit.
- Practiced integer division (`/`) for removing the last digit.
- Learned how to check even and odd numbers using `% 2`.

**Concepts:** Arrays, Loops, Digit Counting, Modulo, Integer Division.
