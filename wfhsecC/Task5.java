package wfhsecC;
public class Task5{
    static int sum(int[] p, int l, int r) {
        return p[r] - p[l];
    }
    static int solve(int[] a, int x, int y) {
        int n = a.length;
        int[] p = new int[n + 1];
        for (int i = 0; i < n; i++)
            p[i + 1] = p[i] + a[i];
        int best = Integer.MIN_VALUE;
        int left = Integer.MIN_VALUE;
        for (int i = x; i + y <= n; i++) {
            left = Math.max(left, sum(p, i - x, i));
            best = Math.max(best, left + sum(p, i, i + y));
        }
        return best;
    }
    public static void main(String[] args) {
        int[] a = {1, 2, -1, 4, -2, 3};

        System.out.println(Math.max(
            solve(a, 2, 1), solve(a, 1, 2)
        ));
    }
}