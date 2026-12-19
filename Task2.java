import java.util.*;
import java.io.*;

public class Task2 {
    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(in.readLine());
        long[] pref = new long[n + 1];
        StringTokenizer st = new StringTokenizer(in.readLine());
        for (int i = 0; i < n; i++)
            pref[i + 1] = pref[i] + Long.parseLong(st.nextToken());

        StringBuilder sb = new StringBuilder();
        int q = Integer.parseInt(in.readLine());
        for (int i = 0; i < q; i++) {
            st = new StringTokenizer(in.readLine());
            int l = Integer.parseInt(st.nextToken());
            int r = Integer.parseInt(st.nextToken());
            sb.append(pref[r + 1] - pref[l]).append('\n');
        }
        System.out.print(sb);
    }
}