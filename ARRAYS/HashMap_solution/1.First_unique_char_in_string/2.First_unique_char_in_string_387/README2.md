# Day 30 – LeetCode 242: Valid Anagram

**LeetCode Problem:** 242 – Valid Anagram

**Difficulty:** Easy

**Topic:** HashMap, String, Frequency Counting

## Problem Statement

Given two strings `s` and `t`, determine whether `t` is an anagram of `s`.

Two strings are anagrams if they contain the same characters with the same frequencies, regardless of their order.

## Approach: Single HashMap (Frequency Increment and Decrement)

I solved this problem using a single HashMap to track the frequency of characters in both strings.

### Steps

1. Create a HashMap with Character as the key and Integer as the value.
2. Convert both strings into character arrays.
3. Traverse the first character array:
   - Increase the frequency of each character.
   - If the character is new, initialize its frequency to 1.
4. Traverse the second character array:
   - Decrease the frequency of each character.
   - If the
