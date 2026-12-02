import sys
def main():
    d = sys.stdin.buffer.read().split()
    t = int(d[0]); pos = 1
    out = []
    for _ in range(t):
        n = int(d[pos]); m = int(d[pos + 1]); pos += 2
        eu = [0] * n
        ev = [0] * n
        for i in range(1, n):
            eu[i] = int(d[pos]); ev[i] = int(d[pos + 1]); pos += 2
        e = [int(x) for x in d[pos:pos + m]]
        pos += m
        k = [1] * (n + 1)
        s = [0] * n
        xu = [0] * m
        xv = [0] * m
        for i in range(m):
            j = e[i]; u = eu[j]; v = ev[j]
            ku = k[u]; kv = k[v]; sp = s[j]
            xu[i] = ku - sp
            xv[i] = kv - sp
            nk = ku + kv - sp
            k[u] = nk; k[v] = nk; s[j] = nk
        r = [1] * (n + 1)
        s = [0] * n
        ans = [0] * m
        for i in range(m - 1, -1, -1):
            j = e[i]; u = eu[j]; v = ev[j]
            ru = r[u]; rv = r[v]; sq = s[j]
            ans[i] = xu[i] * (rv - sq) + xv[i] * (ru - sq)
            nr = ru + rv - sq
            r[u] = nr; r[v] = nr; s[j] = nr
        out.append(" ".join(map(str, ans)))
    sys.stdout.write("\n".join(out) + "\n")
main()
