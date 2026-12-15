package wfhsecA;
import java.util.*;
public class Task7{
    public static void main(String[] args) {
        int[] arr = {1, 2, 1, 3, 4, 2};
        Set<Integer> set = new HashSet<>();
        int max = 0, start = 0, end = 0;
        for (int i = 0; i < arr.length; i++) {
            set.clear();
            for (int j = i; j < arr.length; j++) {
                set.add(arr[j]);
                if (set.size() > max) {
                    max = set.size();
                    start = i;
                    end = j;
                }
            }
        }
        System.out.println("Distinct: " + max);
        for (int i = start; i <= end; i++)
            System.out.print(arr[i] + " ");
    }
}
