package wfhsectionD;

import java.util.HashMap;

public class Task1 {
    public static void main(String[] args) {
        int[] a={1,2,3};
        int k=3,sum=0,count=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,1);
        for(int n:a){
            sum+=n;
            count+=map.getOrDefault(sum-k, 0);
        }
        System.out.println(count);
    }
    
}
