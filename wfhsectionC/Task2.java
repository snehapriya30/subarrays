package wfhsectionC;
public class Task2 {
    public static void main(String[] args) {
        int[] a={1,2,3,4,6,9};
        int cs=a[0];
        int ms=a[0];
        for(int i=1;i<a.length;i++){
            cs=Math.min(a[i],cs+a[i]);
            ms=Math.min(ms,cs);
        }
        System.out.println(ms);
    }
    
}
