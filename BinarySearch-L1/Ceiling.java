import java.util.*;
public class Ceiling {
    public static void main(String[] args) {
        int[] a={3,6,9,12,15};
        int target=10;
        int ans=-1;
        int low=0;
        int high=a.length-1;
        int mid;
        while(low<=high){
            mid=(low+high)/2;
            if(a[mid]==target) {
               ans=a[mid];
               break;
            } else if(a[mid]<target) {
                low=mid+1;
            } else {
                high=mid-1;
                ans=a[mid];
            }
        }
        System.out.println(ans);
    }
}