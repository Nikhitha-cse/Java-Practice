import java.util.*;
public class Minimum {
    public static void main(String[] args) {
        int[] a={4,5,6,7,1,2,3};
        int low=0;
        int high=a.length-1;
        while(low<high) {
            int mid=(low+high)/2;
            if(a[mid] > a[high]) {
                low=mid+1;
            }
            else if(a[mid] <= a[high]) {
                high=mid;
            }
        }
        System.out.println(a[low]);
    }
}