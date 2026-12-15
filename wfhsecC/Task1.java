package wfhsecC;
public class Task1 {
    public static void main(String[] args) {
        int[] a = {1, 2, -1, 4, -2, 3};
        int k = 3, n = a.length;
        int[] p = new int[n + 1];
        for (int i = 0; i < n; i++)
            p[i + 1] = p[i] + a[i];
        int min = 0, ans = Integer.MIN_VALUE;
        for (int i = k; i <= n; i++) {
            min = Math.min(min, p[i - k]);
            ans = Math.max(ans, p[i] - min);
        }
        System.out.println(ans);
    }
}
