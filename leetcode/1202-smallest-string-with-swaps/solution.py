from typing import List
class Solution:
    def smallestStringWithSwaps(self, s: str, pairs: List[List[int]]) -> str:
        n = len(s)
        parent = list(range(n))
        def find(x):
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x
        for a, b in pairs:
            parent[find(a)] = find(b)
        groups = {}
        for i in range(n):
            groups.setdefault(find(i), []).append(i)
        res = [""] * n
        for idx in groups.values():
            chars = sorted(s[i] for i in idx)
            for i, c in zip(idx, chars):
                res[i] = c
        return "".join(res)
