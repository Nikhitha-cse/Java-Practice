import java.util.*;
public class First {
    public static void main(String[] args) {
        int[] a={1,2,3,4,4,5};
        int target=4;
        int ans=-1;
        int low=0;
        int high=a.length-1;
        while(low<=high) {
            int mid=(low+high)/2;
            if(a[mid]==target) {
                ans=mid;
                high=mid-1;
            }
            else if(a[mid]>target) {
                high=mid-1;
            } else  {
                   low=mid+1;
            } 
        }
        System.out.println(ans);
    
}
}