package wfhsecB;
public class Task6 {
    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 1, 5, 3};
        int k = 3, x = 10, sum = 0, count = 0;
        for (int i = 0; i < k; i++)
            sum += arr[i];
        if (sum > x) count++;
        for (int i = k; i < arr.length; i++) {
            sum += arr[i] - arr[i-k];
            if (sum > x) count++;
        }
        System.out.println(count);
    }
}