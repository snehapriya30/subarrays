package wfhsectionC;
public class Task8{
    public static void main(String[] args) {
        int[] arr = {1, 2, -1, 4, -2, 3};
        int n = arr.length;
        int[] left = new int[n];
        int[] right = new int[n];
        int current = arr[0];
        left[0] = arr[0];
        for (int i = 1; i < n; i++) {
            current = Math.max(arr[i], current + arr[i]);
            left[i] = Math.max(left[i - 1], current);
        }
        current = arr[n - 1];
        right[n - 1] = arr[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            current = Math.max(arr[i], current + arr[i]);
            right[i] = Math.max(right[i + 1], current);
        }
        int answer = Integer.MIN_VALUE;
        for (int i = 0; i < n - 1; i++) {
            answer = Math.max(answer, left[i] + right[i + 1]);
        }
        System.out.println("Maximum Sum: " + answer);
    }
}
