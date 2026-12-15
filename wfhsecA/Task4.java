package wfhsecA;
public class Task4 {
    public static void main(String[] args) {
        int[] arr = {2, 4, 3, 6, 8};
        int count = 0, len = 0;

        for (int n : arr) {
            if (n % 2!= 0) {
                len++;
                count += len;
            } else {
                len = 0;
            }
        }

        System.out.println(count);
    }
}
