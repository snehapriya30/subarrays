package wfhsecB;
import java.util.*;
public class Task7 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 1, 3, 4, 2, 3};
        int k = 4, max = 0, start = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0)+1);
            if (i >= k) {
                int n = arr[i-k];
                map.put(n, map.get(n)-1);
                if (map.get(n) == 0) map.remove(n);
            }
            if (i >= k-1 && map.size() > max) {
                max = map.size();
                start = i-k+1;
            }
        }
        System.out.println("Distinct: " + max);
        for (int i = start; i < start+k; i++)
            System.out.print(arr[i] + " ");
    }
}