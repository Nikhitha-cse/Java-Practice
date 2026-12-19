import java.util.*;
public class TwoOverlap {
    public static void main(String[] args) {
        int[] a={1,2,3,4,5,6};
        int l=2;
        int m=3;
        int lsum=0;
        int msum=0;
        
        for(int i=0;i<l;i++) {
           lsum=lsum+a[i];
        }
        for(int j=l;j<l+m;j++) {
            msum=msum+a[j];
        }
        int total=lsum+msum;
        int maxsum=total;
        int bestl=lsum;

        for(int i=l+m;i<a.length;i++){
        msum=msum-a[l] + a[i];
        lsum=lsum-a[i-l-m] + a[i-m];
        bestl=Math.max(lsum,bestl);
        int curtotal=bestl+msum;
        maxsum=Math.max(curtotal,maxsum);
        }
        
        System.out.println(maxsum);
    

        
    }
}