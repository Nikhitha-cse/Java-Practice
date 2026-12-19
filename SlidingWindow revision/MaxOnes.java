import java.util.*;
public class MaxOnes {
    public static void main(String[] args) {
         int[] a={1,1,1,0,1,1,0};
         int k=4;
         int count=0;
         int maxcount=0;
         for(int i=0;i<k;i++) {
            if(a[i]==1) {
                count++;
            }
         }
            maxcount=count;

            for(int i=k;i<a.length;i++) {
                if(a[i-k] == 1) {
                    count--;
                }
                if(a[i]==1) {
                    count++;
                }
                maxcount=Math.max(maxcount,count);
            }
System.out.println(maxcount);
         
    }
}