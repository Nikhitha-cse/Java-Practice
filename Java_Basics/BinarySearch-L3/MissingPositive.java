import java.util.*;
public class MissingPositive {
    public static void main(String[] args) {
        int[] a={2,3,4,7,11};
        int k=5;
        int low=0;
        int high=a.length-1;
        while(low<=high) {
        int mid=(low+high)/2;
        int missing=a[mid]-(mid+1);
        if(missing < k) {
            low=mid+1;
        } else {
            high=mid-1;
        }
        }
        int ans=low+k;
        System.out.println(ans);

    }
}