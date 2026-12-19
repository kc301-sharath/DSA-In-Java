# Day 39 – LeetCode 2119: A Number After a Double Reversal

## Problem Description

Given an integer `num`, reverse its digits twice and check whether the final number is equal to the original number.

Return `true` if both numbers are equal; otherwise, return `false`.

## Approach: Digit Reversal Using While Loops

1. Store the original number in a separate variable to preserve its value.
2. Use the first `while` loop to reverse the original number.
3. Store the first reversed number in another variable.
4. Use the second `while` loop to reverse the first reversed number.
5. Compare the final reversed number with the original number.
6. Return `true` if they are equal; otherwise, return `false`.

## Example

**Input:** `num = 526`

**First reversal:** `625`

**Second reversal:** `526`

**Output:** `true`

## Complexity Analysis

- **Time Complexity:** O(d), where d is the number of digits in the given number.
- **Space Complexity:** O(1), as only a fixed number of variables are used.

## Concepts Learned

- While loops
- Digit extraction using modulo (`%`)
- Integer division (`/`)
- Reversing a number
- Preserving the original variable
- Conditional statements

## Difficulty

Easy

## LeetCode

[2119 – A Number After a Double Reversal](https://leetcode.com/problems/a-number-after-a-double-reversal/)
