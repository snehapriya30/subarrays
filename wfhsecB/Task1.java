package wfhsecB;
public class Task1{
    public static void main(String[] args) {
        int[] arr = {1, 12, -5, -6, 50, 3};
        int k = 4, sum = 0, max = Integer.MIN_VALUE;
        for (int i = 0; i < k; i++)
            sum += arr[i];
        max = sum;
        for (int i = k; i < arr.length; i++) {
            sum += arr[i] - arr[i-k];
            max = Math.max(max, sum);
        }
        System.out.println((double) max/k);
    }
}