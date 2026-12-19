import java.util.*;
import java.io.*;

public class Task5 {
    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(in.readLine());
        int n = Integer.parseInt(st.nextToken());
        long k = Long.parseLong(st.nextToken());

        Map<Long, Integer> cnt = new HashMap<>();
        cnt.put(0L, 1);
        long pref = 0, ans = 0;
        st = new StringTokenizer(in.readLine());
        for (int i = 0; i < n; i++) {
            pref += Long.parseLong(st.nextToken());
            ans += cnt.getOrDefault(pref - k, 0);
            cnt.put(pref, cnt.getOrDefault(pref, 0) + 1);
        }
        System.out.println(ans);
    }
}