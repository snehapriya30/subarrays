package wfhsecC;
public class Task3 {
    public static void main(String[] args) {
        int[] a = {1, -2, 3, -4, 5, 6};
        int cur = a[0], ans = a[0];
        for (int i = 1; i < a.length; i++) {
            if ((a[i] > 0 && a[i - 1] < 0) ||
                (a[i] < 0 && a[i - 1] > 0))
                cur += a[i];
            else
                cur = a[i];
            ans = Math.max(ans, cur);
        }
        System.out.println(ans);
    }
}