# Day 34 – LeetCode 771: Jewels and Stones

## Problem

Given two strings `jewels` and `stones`, determine how many characters in `stones` are also present in `jewels`.

Each character in `stones` represents one stone. Uppercase and lowercase letters are considered different.

## Approach: HashMap (Frequency Counting)

1. Create a `HashMap<Character, Integer>` to store the frequency of each character in the `stones` string.
2. Traverse the `stones` string using an enhanced for loop.
3. If a character already exists in the HashMap, increment its frequency.
4. Otherwise, insert the character with a frequency of 1.
5. Traverse the `jewels` string.
6. Check whether each jewel character exists in the HashMap using `containsKey()`.
7. If it exists, add its frequency to `sum`.
8. Return the final value of `sum`.

## Example

**Input:**

```text
jewels = "aA"
stones = "aAAbbbb"
```

**HashMap:**

```text
a → 1
A → 2
b → 4
```

**Output:**

```text
3
```

**Explanation:**

The jewels are `a` and `A`.

- `a` occurs once.
- `A` occurs twice.

Total jewels = 1 + 2 = 3.

## Complexity Analysis

- **Time Complexity:** O(n + m)
  - n = length of `stones`.
  - m = length of `jewels`.
  - Both strings are traversed once.

- **Space Complexity:** O(k)
  - k = number of distinct characters in `stones`.
  - The HashMap stores the frequency of distinct characters.

## Concepts Learned

- HashMap frequency counting.
- `containsKey()` method.
- `get()` and `put()` methods.
- Character traversal using `toCharArray()`.
- Enhanced for loop.
- Time and space complexity analysis.

## Key Learning

HashMap can be used to count the frequency of characters and efficiently retrieve their occurrences when needed.
