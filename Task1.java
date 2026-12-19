import java.util.*;
import java.io.*;

public class Task1 {
    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(in.readLine());
        int n = Integer.parseInt(st.nextToken());
        long target = Long.parseLong(st.nextToken());
        long[] nums = new long[n];
        st = new StringTokenizer(in.readLine());
        for (int i = 0; i < n; i++) nums[i] = Long.parseLong(st.nextToken());

        int l = 0, r = n, ans = n;
        while (l < r) {
            int m = (l + r) / 2;
            if (nums[m] >= target) { ans = m; r = m; }
            else l = m + 1;
        }
        System.out.println(ans);
    }
}