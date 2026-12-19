import java.util.*;
public class ShipCapacity {
    public static void main(String[] args) {
        int[] a={1,2,3,4,5,6,7,8,9,10};
        int d=5;
        int low=0;
        int high=0;
        for(int i=0;i<a.length;i++) {
            low=Math.max(a[i],low);
            high=a[i]+high;
        }
        while(low<=high) {
            int mid=low+(high-low)/2;
            int sum=0;
            int count=1;
            for(int i=0;i<a.length;i++) {
                if(sum+a[i]<=mid) {
                    sum=sum+a[i];
                } else {
                    count++;
                    sum=a[i];
                }
            }
            if(count<=d) {
                high=mid-1;
            } else{
                low=mid+1;
            }
        }
        System.out.println(low);
    }
}