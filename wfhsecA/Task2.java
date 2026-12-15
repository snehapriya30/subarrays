package wfhsecA;
public class Task2 {
    public static void main(String[] args) {
        int[] arr = {1, 12, -5, -6, 50, 3};
        int k = 4;
        double min = Double.POSITIVE_INFINITY;
        for (int i = 0; i <= arr.length-k; i++) {
            int sum = 0;
            for (int j = i; j < i+k; j++)
                sum += arr[j];
            min = Math.min(min, (double)sum/k);
        }
        System.out.println(min);
    }
}