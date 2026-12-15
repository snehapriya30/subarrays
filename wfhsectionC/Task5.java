package wfhsectionC;
public class Task5{
    public static void main(String[] args) {
        int[] arr = {5, -3, 5};
        int totalSum = 0;
        int maxSum = arr[0];
        int minSum = arr[0];
        int maxCurrent = arr[0];
        int minCurrent = arr[0];
        for (int i = 0; i < arr.length; i++) {
            totalSum += arr[i];
            if (i > 0) {
                maxCurrent = Math.max(arr[i], maxCurrent + arr[i]);
                minCurrent = Math.min(arr[i], minCurrent + arr[i]);
            }
            maxSum = Math.max(maxSum, maxCurrent);
            minSum = Math.min(minSum, minCurrent);
        }
        if (maxSum < 0) {
            System.out.println("Maximum Circular Sum: " + maxSum);
        } else {
            System.out.println("Maximum Circular Sum: "
                    + Math.max(maxSum, totalSum - minSum));
        }
    }
}