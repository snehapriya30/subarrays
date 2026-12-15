package wfhsectionC;
public class Task7 {
    public static void main(String[] args) {
        int[] arr = {1, -2, 0, 3};
        int noDelete = arr[0];
        int oneDelete = Integer.MIN_VALUE;
        int answer = arr[0];
        for (int i = 1; i < arr.length; i++) {
            oneDelete = Math.max(noDelete,oneDelete == Integer.MIN_VALUE? Integer.MIN_VALUE: oneDelete + arr[i]);
            noDelete = Math.max(arr[i], noDelete + arr[i]);
            answer = Math.max(answer, Math.max(noDelete, oneDelete));
        }
        System.out.println("Maximum Sum: " + answer);
    }
}
