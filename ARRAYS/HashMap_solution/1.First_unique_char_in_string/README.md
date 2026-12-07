# Day 29 – First Unique Character in a String

**LeetCode Problem:** [387 – First Unique Character in a String](https://leetcode.com/problems/first-unique-character-in-a-string/)

**Difficulty:** Easy

**Topic:** HashMap, String, Frequency Counting

## Problem Statement

Given a string `s`, find the first non-repeating character and return its index. If it does not exist, return `-1`.

## Approach: HashMap (Frequency Counting)

1. Convert the given string into a character array using `toCharArray()`.
2. Create a HashMap to store each character and its frequency.
3. Traverse the character array:
   - If the character already exists, increment its frequency.
   - Otherwise, insert it with frequency 1.
4. Traverse the original string again from left to right.
5. Check the frequency of each character using `map.get()`.
6. If the frequency is 1, return its index.
7. If no unique character exists, return `-1`.

## Example

**Input:**

```text
s = "leetcode"
```

**Output:**

```text
0
```

**Explanation:**

The character `l` appears only once and is the first non-repeating character.

## Complexity Analysis

- **Time Complexity:** O(n) – Two separate traversals of the string.
- **Space Complexity:** O(k) – HashMap stores the frequencies of distinct characters, where k is the number of distinct characters.

## Key Concepts Learned

- String to character array conversion using `toCharArray()`.
- HashMap key-value pairs.
- `containsKey()` method.
- `getOrDefault()` method.
- Character frequency counting.
- Iterating through a HashMap.
- Optimizing nested-loop approaches using HashMap.

## Key Learning

Using a HashMap for frequency counting avoids repeated character comparisons and improves the time complexity from O(n²) to O(n).

**Status:** Solved Successfully ✅
