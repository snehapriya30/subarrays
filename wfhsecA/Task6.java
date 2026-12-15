package wfhsecA;
import java.util.*;
public class Task6 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 1, 4};
        Set<Integer> set = new HashSet<>();
        for (int n : arr)
            set.add(n);
        int target = set.size(), min = arr.length;
        Map<Integer, Integer> map = new HashMap<>();
        for (int l = 0, r = 0; r < arr.length; r++) {
            map.put(arr[r], map.getOrDefault(arr[r], 0)+1);
            while (map.size() == target) {
                min = Math.min(min, r-l+1);
                int x = arr[l++];
                map.put(x, map.get(x)-1);
                if (map.get(x) == 0)
                    map.remove(x);
            }
        }
        System.out.println(min);
    }
}