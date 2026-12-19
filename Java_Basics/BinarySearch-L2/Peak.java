import java.util.*;
public class Peak {
    public static void main(String[] args) {
        int[] a={1,3,5,4,2};
        int ans=-1;
        int low=0;
        int high=a.length-1;
        while(low<=high) {
            int mid=(low+high)/2;
            if(a[mid] < a[mid+1]){
            low=mid+1;
            }
            else {
                ans=a[mid];
                high=mid-1;
            }
        }
        System.out.println(ans);
    }
}