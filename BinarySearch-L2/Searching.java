import java.util.*;
public class Searching {
    public static void main(String[] args) {
        int[] a={4,5,6,7,0,1,2};
        int target=0;
        int low=0;
        int high=a.length-1;
        int ans=-1;
        while(low <= high) {
            int mid=(low+high)/2;
            if(a[mid]==target) {
                  ans=mid;
                  break;
            } else if(a[low] <= a[mid]) {
                if(target>=a[low] && target<=a[mid]){
                    high=mid-1;
                } else {
                    low=mid+1;
                }
            }
            else {
                if(target >= a[mid] && target <= a[high]) {
                    low=mid+1;
                } else{
                    high=mid-1;
                }
            }
        }
        System.out.println(ans);
    }
}