package wfhsecD;
import java.util.*;
public class Task1{
    public static void main(String[] args) {
        int[] a = {2, 3, 4, 5};
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int sum = 0, count = 0;
        for (int x : a) {
            sum += (x % 2 == 0) ? 1 : -1;
            count += map.getOrDefault(sum, 0);
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }
        System.out.println(count);
    }
}