# Day 32 – Maximum Number of Words Found in Sentences

**LeetCode Problem:** 2114 – Maximum Number of Words Found in Sentences

**Difficulty:** Easy

**Topic:** Array, String

## Problem Statement

Given an array of strings `sentences`, find the maximum number of words present in a single sentence.

## Approach: Counting Spaces

1. Initialize `max = 0` to store the maximum number of words.
2. Iterate through each sentence using an enhanced for loop.
3. Initialize `count = 0` for each sentence.
4. Convert the sentence into a character array using `toCharArray()`.
5. Traverse each character and increment `count` whenever a space is encountered.
6. Since the number of words is equal to the number of spaces plus one, calculate `count + 1`.
7. Update the maximum word count using `Math.max()`.
8. Return `max`.

## Example

**Input:**

```text
["alice and bob love coding",
 "i think so too",
 "this is great thanks very much"]
```

**Output:**

```text
6
```

## Complexity Analysis

- **Time Complexity:** O(n × m), where n is the number of sentences and m is the average length of a sentence.
- **Space Complexity:** O(m) for the character array created by `toCharArray()` for each sentence.

## Key Concepts Learned

- Enhanced for loop
- String `toCharArray()` method
- Character traversal
- Counting spaces to calculate words
- `Math.max()` method

## Status

- [x] Solved successfully
- [x] Java implementation completed
