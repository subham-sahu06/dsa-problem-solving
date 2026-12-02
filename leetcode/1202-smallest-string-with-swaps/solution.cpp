#include <bits/stdc++.h>
using namespace std;
class Solution {
    vector<int> parent;
    int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
public:
    string smallestStringWithSwaps(string s, vector<vector<int>>& pairs) {
        int n = s.size();
        parent.resize(n);
        iota(parent.begin(), parent.end(), 0);
        for (auto& p : pairs) parent[find(p[0])] = find(p[1]);
        vector<array<int, 26>> cnt(n);
        for (int i = 0; i < n; i++) cnt[find(i)][s[i] - 'a']++;
        vector<int> ptr(n, 0);
        string res(n, 'a');
        for (int i = 0; i < n; i++) {
            int r = find(i);
            while (cnt[r][ptr[r]] == 0) ptr[r]++;
            cnt[r][ptr[r]]--;
            res[i] = 'a' + ptr[r];
        }
        return res;
    }
};
