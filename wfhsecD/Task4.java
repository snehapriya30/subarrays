package wfhsecD;
import java.util.*;
public class Task4{
    public static void main(String[] args) {
        int[] a = {2, 7, 6, 1, 4, 5};
        int k = 3, sum = 0, max = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        for (int i = 0; i < a.length; i++) {
            sum = ((sum + a[i]) % k + k) % k;
            if (map.containsKey(sum))
                max = Math.max(max, i - map.get(sum));
            else
                map.put(sum, i);
        }
        System.out.println(max);
    }
}