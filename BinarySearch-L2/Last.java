import java.util.*;
public class Last {
    public static void main(String[] args) {
        int[] a={1,1,3,4,5};
        int target=1;
        int ans=-1;
        int low=0;
        int high=a.length-1;
        while(low<=high) {
            int mid=(low+high)/2;
            if(a[mid]==target) {
                ans=mid;
                low=mid+1;
            } else if(a[mid]<target) {
                low=mid+1;
            } else {
                high=mid-1;
            }
        }
        System.out.println(ans);
    }
}