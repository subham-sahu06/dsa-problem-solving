import java.util.*;
class Solution {
    private int[] parent;
    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        for (List<Integer> p : pairs) parent[find(p.get(0))] = find(p.get(1));
        int[][] cnt = new int[n][];
        for (int i = 0; i < n; i++) {
            int r = find(i);
            if (cnt[r] == null) cnt[r] = new int[26];
            cnt[r][s.charAt(i) - 'a']++;
        }
        int[] ptr = new int[n];
        char[] res = new char[n];
        for (int i = 0; i < n; i++) {
            int r = find(i);
            while (cnt[r][ptr[r]] == 0) ptr[r]++;
            cnt[r][ptr[r]]--;
            res[i] = (char) ('a' + ptr[r]);
        }
        return new String(res);
    }
}
