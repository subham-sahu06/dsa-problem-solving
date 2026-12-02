#include <bits/stdc++.h>
using namespace std;
int main() {
    int t;
    if (scanf("%d", &t) != 1) return 0;
    string out;
    while (t--) {
        int n, m;
        if (scanf("%d %d", &n, &m) != 2) return 0;
        vector<int> eu(n), ev(n), e(m);
        for (int i = 1; i < n; i++) if (scanf("%d %d", &eu[i], &ev[i]) != 2) return 0;
        for (int i = 0; i < m; i++) if (scanf("%d", &e[i]) != 1) return 0;
        vector<long long> k(n + 1, 1), s(n, 0), xu(m), xv(m);
        for (int i = 0; i < m; i++) {
            int j = e[i], u = eu[j], v = ev[j];
            xu[i] = k[u] - s[j];
            xv[i] = k[v] - s[j];
            long long nk = k[u] + k[v] - s[j];
            k[u] = k[v] = s[j] = nk;
        }
        vector<long long> r(n + 1, 1), ans(m);
        fill(s.begin(), s.end(), 0);
        for (int i = m - 1; i >= 0; i--) {
            int j = e[i], u = eu[j], v = ev[j];
            ans[i] = xu[i] * (r[v] - s[j]) + xv[i] * (r[u] - s[j]);
            long long nr = r[u] + r[v] - s[j];
            r[u] = r[v] = s[j] = nr;
        }
        for (int i = 0; i < m; i++) {
            out += to_string(ans[i]);
            out += i + 1 < m ? ' ' : '\n';
        }
    }
    fputs(out.c_str(), stdout);
}
