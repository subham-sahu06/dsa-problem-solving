# 2292H - Missed Call

https://codeforces.com/problemset/problem/2292/H

## Idea

A piece of news from x reaches v exactly when the unique tree path from x to v can be walked with calls in increasing time order. So S counts the ordered pairs (x, v) that have such a walk.

Take call i on edge e = (a, b) and a pair with x on a's side and v on b's side. The walk must cross e at some call on e. Every call on e between the earliest possible crossing and the latest possible crossing works. So missing call i breaks the pair only when call i is both the earliest and the latest crossing.

- Call i is the earliest crossing when the news of x first reaches a after the previous call p on e (or x = a and there is no previous call). The count of such x is the number of new pieces a learned since call p, which is size(a before i) - size(after p).
- Call i is the latest crossing when, running the calls backwards, v is first reached from b before the next call q on e. By the same argument backwards in time, the count is size_back(b after i) - size_back(after q).

So the answer for call i is X_a * Y_b + X_b * Y_a.

The sizes can be simulated without sets. After a call on e both ends know the same set of size s. Until the next call on e, a only learns news from its side and b only from its side. So the new size after a call is size(a) + size(b) - s, where s is the size after the previous call on e (0 if none). The backward pass uses the same rule on the reversed calls.

Checked against the sample and a brute force on 9000 random small trees.

## Complexity

O(n + m) per test.
