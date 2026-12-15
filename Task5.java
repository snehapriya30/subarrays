public class Task5{
    public static void main(String[] args) {
        int[] arr = {5, -3, 5};
        int max = arr[0], min = arr[0], result = arr[0];
        for (int n : arr) {
            if (n < 0) {
                int temp = max;
                max = min;
                min = temp;
            }
            max = Math.max(n, max * n);
            min = Math.min(n, min * n);
            result = Math.max(result, max);
        }
        System.out.println(result);
    }
}
