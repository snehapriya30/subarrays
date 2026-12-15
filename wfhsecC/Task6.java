package wfhsecC;
public class Task6 {
    public static void main(String[] args) {
        int[] a = {1, 2, 1, 2, 6, 7, 5, 1};
        int k = 2, n = a.length;
        int m = n - k + 1;
        int[] w = new int[m];
        int s = 0;
        for (int i = 0; i < n; i++) {
            s += a[i];
            if (i >= k) s -= a[i - k];
            if (i >= k - 1) w[i - k + 1] = s;
        }
        int[] left = new int[m], right = new int[m];
        left[0] = 0;
        for (int i = 1; i < m; i++)
            left[i] = w[i] > w[left[i - 1]] ? i : left[i - 1];
        right[m - 1] = m - 1;
        for (int i = m - 2; i >= 0; i--)
            right[i] = w[i] >= w[right[i + 1]] ? i : right[i + 1];
        int max = Integer.MIN_VALUE;
        int a1 = 0, a2 = 0, a3 = 0;
        for (int j = k; j < m - k; j++) {
            int i = left[j - k];
            int l = right[j + k];
            int total = w[i] + w[j] + w[l];
            if (total > max) {
                max = total;
                a1 = i;
                a2 = j;
                a3 = l;
            }
        }
        System.out.println(max);
        System.out.println(a1 + " " + a2 + " " + a3);
    }
}