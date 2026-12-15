package wfhsectionD;

import java.util.HashMap;

public class Task3 {
    public static void main(String[] args) {
        int[] a={1,2,2,3,4,5,6,7,8};
        int k=7,sum=0,max=0;
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<a.length;i++){
            sum+=a[i];
            if(sum==k)
                max=i+1;
            if(map.containsKey(sum-k))
                max=Math.max(max,i-map.get(sum-k));
            map.putIfAbsent(sum,i);
        }
        System.out.println(max);
    }

    
}
