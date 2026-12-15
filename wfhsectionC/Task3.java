package wfhsectionC;
public class Task3{
    public static void main(String[] args) {
        int[] a={-1,-2,-3,-4,-5,-6,-7,-8};
        int cs=a[0];
        int ms=a[0];
        for(int i=1;i<a.length;i++){
            cs=Math.max(a[i],cs+a[i]);
            ms=Math.max(ms,cs);
        }
        System.out.println(ms);
    }

    
}
