package wfhsecD;
import java.util.*;
public class Task5 {
    public static void main(String[] args) {
        int[] a = {4, 2, 2, 6, 4};
        int k = 6, xor = 0, count = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        for (int x : a) {
            xor ^= x;
            count += map.getOrDefault(xor ^ k, 0);
            map.put(xor, map.getOrDefault(xor, 0) + 1);
        }
        System.out.println(count);
    }
}