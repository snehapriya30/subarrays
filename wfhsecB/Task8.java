package wfhsecB;
import java.util.*;
public class Task8 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 1, 2, 3};
        int k = 2, left = 0, max = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int right = 0; right < arr.length; right++) {
            map.put(arr[right], map.getOrDefault(arr[right], 0)+1);
            while (map.size() > k) {
                int n = arr[left++];
                map.put(n, map.get(n)-1);
                if (map.get(n) == 0) map.remove(n);
            }
            max = Math.max(max, right-left+1);
        }
        System.out.println(max);
    }
}