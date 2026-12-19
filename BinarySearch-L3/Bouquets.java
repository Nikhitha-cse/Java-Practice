import java.util.*;
public class Bouquets {
    public static void main(String[] args) {
        int[] a={1,10,3,10,2};
        int m=3;
        int k=1;
        if(m*k>a.length){
            System.out.println(-1);
            return;
        }
        int low=a[0];
        int high=a[0];
        for(int i=0;i<a.length;i++) {
         low=Math.min(low,a[i]);
         high=Math.max(high,a[i]);
        }
        while(low<=high) {
            int mid=low+(high-low)/2;
            int count=0;
            int bouq=0;
            for(int i=0;i<a.length;i++) {
                if(a[i]<=mid) {
                    count++;
                    if(count==k){
                        bouq++;
                        count=0;
                    }
                } else{
                    count=0;
                }
            }
            if(bouq>=m) {
                high=mid-1;
            } else{
                low=mid+1;
            }
        }
        System.out.println(low);
    }
}