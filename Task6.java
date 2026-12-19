import java.util.*;
import java.io.*;

public class Task6 {
    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(in.readLine());
        long[] s = new long[n], e = new long[n];
        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(in.readLine());
            s[i] = Long.parseLong(st.nextToken());
            e[i] = Long.parseLong(st.nextToken());
        }
        Arrays.sort(s);
        Arrays.sort(e);

        int i = 0, j = 0, cur = 0, best = 0;
        while (i < n) {
            if (s[i] < e[j]) { cur++; i++; }
            else { cur--; j++; }
            best = Math.max(best, cur);
        }
        System.out.println(best);
    }
}