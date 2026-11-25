import java.util.*;
public class Product {
    public static void main(String[] args) {
        int[] a={-2,3,-4,5};
        int curmax=a[0];
        int maxpro=a[0];
        int curmin=a[0];
        int minpro=a[0];
        for(int i=1;i<a.length;i++) {
            int temp=curmax;
            curmax=Math.max(a[i],Math.max(curmax*a[i],curmin*a[i]));
            curmin=Math.min(a[i],Math.min(curmin*a[i],temp*a[i]));
            maxpro=Math.max(curmax,maxpro);
            minpro=Math.min(curmin,minpro);
    }
    System.out.println(maxpro);
}
}