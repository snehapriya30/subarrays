public class Task4 {
    public static void main(String[] args) {
        int[] arr={5,-3,5};
        int sum=0,min=0,max=0;
        int maxsum=arr[0],minsum=arr[0];
        for(int n:arr){
            sum+=n;
            max=Math.max(n,max+n);
            min=Math.min(n,min+n);
            maxsum=Math.max(maxsum,max);
            minsum=Math.min(minsum,min);
        }
        System.out.println((maxsum<0?maxsum:Math.max(maxsum,sum-minsum)));
    }
}
