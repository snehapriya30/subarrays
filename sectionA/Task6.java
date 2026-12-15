package sectionA;
public class Task6 {
    public static void main(String[] args) {
        int[] a={1,2,3};
        int minsum=a[0];
        int sum=a[0];
        for(int i=0;i<a.length;i++){
            sum=Math.min(a[i],sum+a[i]);
            minsum=Math.min(minsum,sum);
        }
        System.out.println(minsum);
    }
    
}
