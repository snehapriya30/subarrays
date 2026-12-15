package wfhsecC;
public class Task8 {
    public static void main(String[] args) {
        int[] a = {-5, 4, -2, 3, -1, 5};
        int k = 2;
        int[] dp = new int[k + 1];
        for (int j = 0; j <= k; j++)
            dp[j] = a[0];
        for (int j = 1; j <= k; j++)
            if (a[0] < 0) dp[j] = 0;
        int ans = dp[k];
        for (int i = 1; i < a.length; i++) {
            int[] next = new int[k + 1];
            next[0] = Math.max(a[i], dp[0] + a[i]);
            for (int j = 1; j <= k; j++) {
                next[j] = Math.max(a[i], dp[j] + a[i]);
                if (a[i] < 0)
                    next[j] = Math.max(next[j], Math.max(0, dp[j - 1]));
            }
            dp = next;
            ans = Math.max(ans, dp[k]);
        }
        System.out.println(ans);
    }
}