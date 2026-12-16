package wfhsecD;
import java.util.*;
public class Task2{
    public static void main(String[] args) {
        int[] a = {1, -2, 3, -4, 5, -6};
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        int sum = 0, max = 0;
        for (int i = 0; i < a.length; i++) {
            sum += a[i] > 0 ? 1 : a[i] < 0 ? -1 : 0;
            if (map.containsKey(sum))
                max = Math.max(max, i - map.get(sum));
            else
                map.put(sum, i);
        }
        System.out.println(max);
    }
}