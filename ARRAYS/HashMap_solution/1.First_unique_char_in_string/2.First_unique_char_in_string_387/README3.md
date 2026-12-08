# Day 30 – LeetCode 242: Valid Anagram

**LeetCode Problem:** 242 – Valid Anagram

**Difficulty:** Easy

**Topic:** String, Sorting, Character Arrays

## Problem Statement

Given two strings `s` and `t`, determine whether `t` is an anagram of `s`.

Two strings are anagrams if they contain the same characters with the same frequencies, regardless of their order.

## Approach: Sorting

I solved this problem by sorting the character arrays of both strings and comparing them.

### Steps

1. Check whether both strings have equal lengths. If not, return `false`.
2. Convert both strings into character arrays using `toCharArray()`.
3. Sort the first character array using `Arrays.sort()`.
4. Sort the second character array using `Arrays.sort()`.
5. Compare both sorted arrays using `Arrays.equals()`.
6. If both arrays are equal, return `true`; otherwise, return `false`.

## Java Concepts Used

- String
- Character arrays
- `toCharArray()`
- `Arrays.sort()`
- `Arrays.equals()`
- Conditional statements

## Complexity Analysis

Let `n` be the length of each string.

- **Time Complexity:** O(n log n)
- \*\*
