import java.util.*;

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[][] a = new long[n][2];
        for (int i = 0; i < n; i++) {
            a[i][0] = sc.nextLong();
            a[i][1] = sc.nextLong();
        }
        Arrays.sort(a, (x, y) -> Long.compare(x[0], y[0]));

        List<long[]> res = new ArrayList<>();
        for (long[] seg : a) {
            if (res.isEmpty() || seg[0] > res.get(res.size() - 1)[1])
                res.add(seg);
            else
                res.get(res.size() - 1)[1] =
                    Math.max(res.get(res.size() - 1)[1], seg[1]);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(res.size()).append('\n');
        for (long[] seg : res)
            sb.append(seg[0]).append(' ').append(seg[1]).append('\n');
        System.out.print(sb);
    }
}