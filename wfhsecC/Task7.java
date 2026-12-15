package wfhsecC;
public class Task7 {
    public static void main(String[] args) {
        int[] a = {-2, 3, -1, 4, -5};
        int no = a[0];
        int one = a[0] < 0 ? 0 : Integer.MIN_VALUE / 2;
        int ans = Math.max(no, one);
        for (int i = 1; i < a.length; i++) {
            int x = a[i];
            int newOne = x < 0
                ? Math.max(0, no)
                : Integer.MIN_VALUE / 2;
            if (one > Integer.MIN_VALUE / 4)
                newOne = Math.max(newOne, one + x);
            no = Math.max(x, no + x);
            one = newOne;
            ans = Math.max(ans, Math.max(no, one));
        }
        System.out.println(ans);
    }
}