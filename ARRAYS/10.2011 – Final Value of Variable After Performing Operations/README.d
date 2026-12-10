# LeetCode 2011 – Final Value of Variable After Performing Operations

## Problem Statement
There is a variable `X`, initially set to `0`. Given an array of strings representing increment and decrement operations, return the final value of `X` after performing all operations.

## Approach: Single Loop

1. Initialize an integer variable `X = 0`.
2. Iterate through the `operations` array using a `for` loop.
3. Check whether the current operation is `"++X"` or `"X++"` using the `equals()` method.
4. If either condition is true, increment `X` by 1.
5. Otherwise, check whether the operation is `"--X"` or `"X--"`.
6. If either condition is true, decrement `X` by 1.
7. After processing all operations, return the final value of `X`.

## Java Concepts Used
- Arrays
- For loop
- If-else conditions
- String `equals()` method
- Increment and decrement operations

## Complexity Analysis
- **Time Complexity:** O(n) – Each operation in the array is processed exactly once.
- **Space Complexity:** O(1) – Only one additional integer variable `X` is used.

## Key Learning
Learned how to compare String values using `equals()`, update a variable inside a loop, and maintain its value across multiple iterations.
