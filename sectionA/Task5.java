package sectionA;
public class Task5{
    public static void main(String[] args) {
        int[] a={1,2,3};
        int maxsum=Integer.MIN_VALUE;
        for(int i=0;i<a.length;i++){
            for(int j=i;j<a.length;j++){
                int sum=0;
                for(int k=i;k<=j;k++){
                    sum+=a[k];
                }
                maxsum = Math.max(maxsum, sum);
            }
        }
        System.out.println("Maximum Sum: " + maxsum);
    }
}
