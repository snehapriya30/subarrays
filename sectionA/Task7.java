package sectionA;
public class Task7 {
    public static void main(String[] args) {
        int[] a={1,2,3,4};
        int even=0;
        for(int i=0;i<a.length;i++){
            int sum=0;
            for(int j=i;j<a.length;j++){
                sum+=a[i];
                if(a[i]%2==0){
                    even++;
                }

            }
        }
        System.out.println(even);
    }
    
}
