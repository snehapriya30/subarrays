package wfht1;
public class Task6 {
    public static void main(String[] args) {
        int[] a={1,2,3,45};
        int k=3;
        int minSum=Integer.MAX_VALUE;
        for(int i=0;i<=a.length-k;i++){
            int sum=0;
            for(int j=i;j<i+k;j++){
                sum+=a[j];
            }
            if(sum<minSum){
                minSum=sum;
            }
        }
        System.out.println(minSum);
    }
    
}
