import java.util.*;
import java.io.*;

public class Task4 {
    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(in.readLine());
        int n = Integer.parseInt(st.nextToken());
        int days = Integer.parseInt(st.nextToken());
        long[] w = new long[n];
        long lo = 0, hi = 0;
        st = new StringTokenizer(in.readLine());
        for (int i = 0; i < n; i++) {
            w[i] = Long.parseLong(st.nextToken());
            lo = Math.max(lo, w[i]);
            hi += w[i];
        }

        while (lo < hi) {
            long m = (lo + hi) / 2;
            if (can(w, m, days)) hi = m;
            else lo = m + 1;
        }
        System.out.println(lo);
    }

    static boolean can(long[] w, long cap, int days) {
        int d = 1;
        long cur = 0;
        for (long x : w) {
            if (cur + x > cap) { d++; cur = 0; }
            cur += x;
        }
        return d <= days;
    }
}