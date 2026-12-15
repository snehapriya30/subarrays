package wfhsecA;
public class Task1 {
    public static void main(String[] args) {
        int[] arr = {1, 12, -5, -6, 50, 3};
        int k = 4;
        double max = Double.NEGATIVE_INFINITY;
        for (int i = 0; i <= arr.length-k; i++) {
            int sum = 0;
            for (int j = i; j < i+k; j++)
                sum += arr[j];
            max = Math.max(max, (double)sum/k);
        }
        System.out.println(max);
    }
}
