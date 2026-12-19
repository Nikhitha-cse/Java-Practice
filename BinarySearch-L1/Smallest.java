import java.util.*;
public class Smallest {
    public static void main(String[] args) {
        int[] a={12,17,21,3,5,8};
        int low=0;
        int high=a.length-1;
        while(low<high) {
            int mid=(low+high)/2;
            if(a[mid]>a[high]) {
                low=mid+1;
            } else {
                high=mid;
            }
        }
    System.out.println(a[low]);
    }
}