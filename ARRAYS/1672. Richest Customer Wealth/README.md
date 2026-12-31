# 1672. Richest Customer Wealth

**LeetCode Problem:** [1672. Richest Customer Wealth](https://leetcode.com/problems/richest-customer-wealth/)

## Problem Statement

You are given an `m x n` integer matrix called `accounts`, where `accounts[i][j]` represents the amount of money the ith customer has in the jth bank.

Return the wealth of the richest customer.

A customer's wealth is the total amount of money they have in all their bank accounts.

## Example

**Example 1:**

```text
Input: accounts = [[1,2,3],[3,2,1]]
Output: 6
Explanation:
Customer 1 wealth = 1 + 2 + 3 = 6
Customer 2 wealth = 3 + 2 + 1 = 6
Richest customer wealth = 6
```

**Example 2:**

```text
Input: accounts = [[1,5],[7,3],[3,5]]
Output: 10
Explanation:
Customer 1 wealth = 6
Customer 2 wealth = 10
Customer 3 wealth = 8
Output = 10
```

## Approach: Nested Loops and Array

1. Initialize a variable `max` to store the maximum wealth.
2. Create an integer array `arr` to store the total wealth of each customer.
3. Use an outer loop to traverse each customer.
4. Use an inner loop to calculate the total wealth of each customer's bank accounts.
5. Store each customer's total wealth in `arr[i]`.
6. Traverse the `arr` array and compare each customer's wealth with `max`.
7. Update `max` whenever a greater value is found.
8. Return `max`.

## Java Solution

```java
class Solution {
    public int maximumWealth(int[][] accounts) {
        int max = 0;
        int[] arr = new int[accounts.length];

        for (int i = 0; i < accounts.length; i++) {
            for (int j = 0; j < accounts[i].length; j++) {
                arr[i] += accounts[i][j];
            }
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
            else if (arr[i] < max) {
                max = max;
            }
            else {
                continue;
            }
        }

        return max;
    }
}
```

## Complexity Analysis

Let:

- `m` = Number of customers (rows).
- `n` = Number of bank accounts per customer (columns).

- **Time Complexity:** O(m × n) – The nested loops calculate each customer's wealth, and the final loop finds the maximum wealth.
- **Space Complexity:** O(m) – An additional array stores the total wealth of each customer.

## Key Learnings

- Learned how to traverse a 2D array using nested loops.
- Understood how to calculate row-wise sums.
- Practiced finding the maximum element in an array.
- Learned how to use an additional array to store calculated results.

**Concepts:** 2D Arrays, Nested Loops, Row Sum, Maximum Element.
