import java.util.*;
public class Splitarr {
    public static void main(String[] args) {
        int[] a={7,2,5,10,8};
        int k=2;
        int low=0;
        int high=0;
        for(int i=0;i<a.length;i++) {
            low=Math.max(low,a[i]);
            high=high+a[i];
        }
        while(low<high) {
            int mid=(low+high)/2;
            int sum=0;
            int count=1;
            for(int i=0;i<a.length;i++) {
                if(sum+a[i] <= mid) {
                    sum=sum+a[i];
                } else {
                    count++;
                    sum=a[i];
                }
            }
            if(count <= k) {
                high=mid;
            } else {
                low=mid+1;
            }
        }
        System.out.println(low);
    }
}