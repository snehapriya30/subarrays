package wfht1;
public class Task7 {
    public static void main(String[] args) {
        int[] a={1,2,3,4,5,6,7};
        int maxSum=Integer.MIN_VALUE;
        int start=0;
        int end=0;
        for(int i=0;i<a.length;i++){
            int sum=0;
            for(int j=i;j<a.length;j++){
                sum+=a[j];
            if(sum>maxSum){
                maxSum=sum;
                start=i;
                end=j;
            }
        }
    }
        System.out.println(start);
        System.out.println(end);
    }
    
}
