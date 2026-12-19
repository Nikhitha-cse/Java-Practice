import java.util.*;
public class MinProduct {
    public static void main(String[] args) {
        int[] a={1,2,3,4};
        int minprod=1;
        int maxprod=1;
        for(int i=0;i<a.length;i++) {
            int sum=0;
            int minvalue=a[i];
            for(int j=i;j<a.length;j++) {
                sum=sum+a[j];
                minvalue=Math.min(minvalue,a[j]);
                minprod=sum * minvalue;
                maxprod=Math.max(maxprod,minprod);

            }
        }
        System.out.println(maxprod);

    }
}