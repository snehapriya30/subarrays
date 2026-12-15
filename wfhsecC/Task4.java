package wfhsecC;
public class Task4{
    public static void main(String[] args) {
        int[] a = {2, 7, 9, 3, 1};
        int take = a[0], skip = 0;
        int ans = a[0];
        for (int i = 1; i < a.length; i++) {
            int newTake = skip + a[i];
            int newSkip = Math.max(take, skip);
            take = newTake;
            skip = newSkip;
            ans = Math.max(ans, Math.max(take, skip));
        }
        System.out.println(ans);
    }
}