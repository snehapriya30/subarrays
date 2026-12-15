package wfhsecA;
public class Task5 {
    public static void main(String[] args) {
        int[] arr = {2, 3, 4, 6, 7, 8};
        int len = 1, max = 1;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] % 2 != arr[i-1] % 2)
                len++;
            else
                len = 1;
            max = Math.max(max, len);
        }
        System.out.println(max);
    }
}