package wfht1;
public class Task5 {
    public static void main(String[] args) {
        int[] a={1,2,3,4};
        int k=4;
        int maxsum=Integer.MIN_VALUE;
        for(int i=0;i<=a.length-k;i++){
            int sum=0;
            for(int j=i;j<i+k;j++){
                sum+=a[j];
            }
            if(sum>maxsum){
                maxsum=sum;
            }
        }
        System.out.println(maxsum);
    }
    
}
