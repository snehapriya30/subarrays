package wfht1;
public class Task9 {
    public static void main(String[] args) {
        int[] a={1,2,3,4,5,-3,-2,-4};
        int minlength=0;
        int length=0;
        for(int i=0;i<a.length;i++){
            if(a[i]<0){
                length++;
                if(length>minlength){
                    minlength=length;
                }
                else{
                    length=0;
                }
                
            }
            System.out.println(minlength);
        }
    }
    
}
