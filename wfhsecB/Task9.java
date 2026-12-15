package wfhsecB;
public class Task9 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int k = 2, left = 0, odd = 0, max = 0;
        for (int right = 0; right < arr.length; right++) {
            if (arr[right] % 2 != 0)
                odd++;
            while (odd > k) {
                if (arr[left] % 2 != 0)
                    odd--;
                left++;
            }
            max = Math.max(max, right-left+1);
        }
        System.out.println(max);
    }
}