import java.util.*;
public class Deletion{
    public static void main(String[] args) {
        int[] a={-1,-2,0,3};
        int cursum=a[0];
        int maxsum=a[0];
        int delsum=0;
        for(int i=1;i<a.length;i++) {
            int prev=cursum;
            cursum=Math.max(cursum+a[i],a[i]);
            delsum=Math.max(prev,delsum+a[i]);
            maxsum=Math.max(delsum,cursum);
        }
        System.out.println(maxsum);
        
    }
}