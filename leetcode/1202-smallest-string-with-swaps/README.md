# 1202. Smallest String With Swaps

**Difficulty:** Medium

**Link:** https://leetcode.com/problems/smallest-string-with-swaps/

## Problem
Given a string `s` and pairs of indices that can be swapped any number of times, return the
lexicographically smallest string that can be made.

## Approach
1. Swaps can be chained, so indices connected through pairs form a group where the characters can be
   arranged in any order. Build these groups with a Disjoint Set Union.
2. For each group, sort its characters (a count of the 26 letters per group).
3. Walk the indices from left to right and give each index the smallest unused character of its group.

## Complexity
- Time: O((n + p) * α(n)), where p is the number of pairs
- Space: O(n)
