import java.util.*;
public class UpperBound {
    public static void main(String[] args) {
        int[] a={1,2,4,4,5,7,9};
        int target=4;
        int low=0;
        int high=a.length-1;
        int ans=a.length;
        while(low<=high) {
            int mid=(low+high)/2;
            if(a[mid]<=target) {
                low=mid+1;
            } else {
                ans=mid;
                high=mid-1;
            }
        }
        System.out.println(ans);
    }
}