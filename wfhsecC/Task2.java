package wfhsecC;
import java.util.*;
public class Task2 {
    public static void main(String[] args) {
        int[] a = {2, -1, 3, 4, -2};
        int k = 2, n = a.length;
        int[] p = new int[n + 1];
        for (int i = 0; i < n; i++)
            p[i + 1] = p[i] + a[i];
        Deque<Integer> q = new ArrayDeque<>();
        int ans = Integer.MIN_VALUE;
        for (int i = 1; i <= n; i++) {
            int j = i - 1;
            while (!q.isEmpty() && p[q.peekLast()] >= p[j])
                q.pollLast();
            q.offerLast(j);
            while (q.peekFirst() < i - k)
                q.pollFirst();
            ans = Math.max(ans, p[i] - p[q.peekFirst()]);
        }
        System.out.println(ans);
    }
}