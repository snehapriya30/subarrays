package wfhsecB;
public class Task2{
    public static void main(String[] args) {
        int[] arr = {1, 12, -5, -6, 50, 3};
        int k = 4, sum = 0, min;
        for (int i = 0; i < k; i++)
            sum += arr[i];
        min = sum;
        for (int i = k; i < arr.length; i++) {
            sum += arr[i] - arr[i-k];
            min = Math.min(min, sum);
        }
        System.out.println((double) min/k);
    }
}