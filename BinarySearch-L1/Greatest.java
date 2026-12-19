import java.util.*;
public class Greatest {
    public static void main(String[] args) {
        int[] a={2,4,6,8,10,12};
        int target=9;
        int low=0;
        int high=a.length-1;
        int ans=-1;
        while(low<=high) {
            int mid=(low+high)/2;
            if(a[mid]<target) {
                low=mid+1;
            } else{
                high=mid-1;
                ans=a[mid];
            }
        }
        System.out.println(ans);
    }
}