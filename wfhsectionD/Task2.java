package wfhsectionD;

import java.util.HashSet;

public  class Task2{
    public static void main(String[] args) {
        int[] a={1,2,3,4,5};
        int sum=0;
        boolean found=false;
        HashSet<Integer>set=new HashSet<>();
        for(int n:a){
            sum+=n;
            if(sum==0|| !set.add(sum)){
                found=true;
                break;
            }
        }
        System.out.println(found);
    }

    
}
