import java.util.*;
public class Circular {
    public static void main(String[] args) {
        int[] a={5,-3,5};
        int totalsum=a[0];
        int curmax=a[0];
        int curmin=a[0];
        int maxsum=a[0];
        int minsum=a[0];
        for(int i=1;i<a.length;i++) {
            totalsum += a[i];
            curmax=Math.max(curmax+a[i],curmax);
            maxsum=Math.max(maxsum,curmax);
            curmin=Math.min(curmin+a[i],curmin);
            minsum=Math.min(minsum,curmin);
        }
            if(maxsum < 0) {
                System.out.println(maxsum);
            }else{
                int circlesum=Math.max(maxsum,totalsum-minsum);
            
            System.out.println(circlesum);
            }
          
    }
}