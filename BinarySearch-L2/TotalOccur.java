import java.util.*;
public class TotalOccur {
    public static void main(String[] args) {
        int[] a={1,2,2,2,3,4,5};
        int target=2;
        int first=-1;
        int low=0;
        int high=a.length-1;
        int mid;
        while(low<=high) {
             mid=(low+high)/2;
            if(a[mid]==target) {
                first=mid;
                high=mid-1;
            } else if(a[mid] > target) {
                high=low-1;
            } else {
                low=low+1;
            }
        }
        int last=-1;
         low=0;
         high=a.length-1;
        while(low<=high) {
            mid=(low+high)/2;
            if(a[mid]==target) {
                last=mid;
                low=mid+1;
            } else if(a[mid] > target) {
                high=low-1;
            } else {
                low=low+1;
            }
        }
        int tc=last-first+1;
        System.out.println("Totaloccur: " + tc);
    }
}
