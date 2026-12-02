import java.io.*;
public class Main {
    public static void main(String[] args) throws IOException {
        DataInputStream in = new DataInputStream(new BufferedInputStream(System.in, 1 << 16));
        int t = readInt(in);
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int n = readInt(in), m = readInt(in);
            int[] eu = new int[n], ev = new int[n], e = new int[m];
            for (int i = 1; i < n; i++) {
                eu[i] = readInt(in);
                ev[i] = readInt(in);
            }
            for (int i = 0; i < m; i++) e[i] = readInt(in);
            long[] k = new long[n + 1], s = new long[n], xu = new long[m], xv = new long[m];
            java.util.Arrays.fill(k, 1);
            for (int i = 0; i < m; i++) {
                int j = e[i], u = eu[j], v = ev[j];
                xu[i] = k[u] - s[j];
                xv[i] = k[v] - s[j];
                long nk = k[u] + k[v] - s[j];
                k[u] = nk;
                k[v] = nk;
                s[j] = nk;
            }
            long[] r = new long[n + 1], ans = new long[m];
            java.util.Arrays.fill(r, 1);
            java.util.Arrays.fill(s, 0);
            for (int i = m - 1; i >= 0; i--) {
                int j = e[i], u = eu[j], v = ev[j];
                ans[i] = xu[i] * (r[v] - s[j]) + xv[i] * (r[u] - s[j]);
                long nr = r[u] + r[v] - s[j];
                r[u] = nr;
                r[v] = nr;
                s[j] = nr;
            }
            for (int i = 0; i < m; i++) sb.append(ans[i]).append(i + 1 < m ? ' ' : '\n');
        }
        System.out.print(sb);
    }
    private static int readInt(DataInputStream in) throws IOException {
        int r = 0, b = in.read();
        while (b < '0') b = in.read();
        while (b >= '0') {
            r = r * 10 + b - '0';
            b = in.read();
        }
        return r;
    }
}
