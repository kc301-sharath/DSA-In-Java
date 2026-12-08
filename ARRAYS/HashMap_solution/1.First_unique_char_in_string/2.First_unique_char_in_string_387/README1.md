# Day 30 – LeetCode 242: Valid Anagram

**LeetCode Problem:** 242 – Valid Anagram

**Difficulty:** Easy

**Topic:** HashMap, String, Frequency Counting

## Problem Statement

Given two strings `s` and `t`, determine whether `t` is an anagram of `s`.

Two strings are anagrams if they contain the same characters with the same frequencies, regardless of their order.

## Approach: Two HashMaps

I solved this problem using two HashMaps to store the character frequencies of both strings.

### Steps

1. Create two HashMaps: `map1` and `map2`.
2. Check whether both strings have equal lengths. If not, return `false`.
3. Convert both strings into character arrays.
4. Traverse the first character array and store the frequency of each character in `map1`.
5. Traverse the second character array and store the frequency of each character in `map2`.
6. Iterate through `map1` using `entrySet()`.
7. Retrieve the character using `getKey()` and its frequency using `getValue()`.
8. Compare the frequency with the corresponding character frequency in `map2` using `getOrDefault()`.
9. If any frequency differs, return `false`.
10. If all frequencies match, return `true`.

## Java Concepts Used

- HashMap
- `put()`
- `getOrDefault()`
- `containsKey()`
- `entrySet()`
- `getKey()`
- `getValue()`
- Enhanced for loop
- Character frequency counting

## Complexity Analysis

Let `n` be the length of each string and `k` be the number of distinct characters.

- **Time Complexity:** O(n) average
- **Space Complexity:** O(k)

Both HashMaps store character frequencies, and each string is traversed once.

## Key Learning

- Learned how to compare two HashMaps without using nested loops.
- Understood how `Map.Entry`, `getKey()` and `getValue()` work.
- Practised character frequency counting using two HashMaps.
- Understood how `getOrDefault()` helps retrieve corresponding frequencies.

## Other Approaches Explored

1. Single HashMap – Incrementing frequencies for the first string and decrementing them for the second string.
2. Sorting – Sorting both character arrays and comparing them using `Arrays.equals()`.

## Result

Successfully implemented the two-HashMap frequency-counting approach for Valid Anagram.
