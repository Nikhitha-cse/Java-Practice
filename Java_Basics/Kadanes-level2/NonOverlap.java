import java.util.*;
public class NonOverlap {
    public static void main(String[] args) {
        int[] a={1,2,3,4,5,6};
        int l=2;
        int m=3;
        int maxsum=Integer.MIN_VALUE;
        for(int i=0;i<=a.length-l;i++) {
              int sum1=0;
            for(int j=i;j<i+l;j++){
           sum1=sum1+a[j];
            }
        for(int k=i+l;k<=a.length-m;k++) {
              int sum2=0;
            for(int x=k;x<k+m;x++) {
                sum2=sum2+a[x];
            }
            int total=sum1+sum2;
            maxsum=Math.max(maxsum,total);
        }
    }
    System.out.println(maxsum);
}
}