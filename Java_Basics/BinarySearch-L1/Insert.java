import java.util.*;
public class Insert {
    public static void main(String[] args) {
        int[] a={1,3,5,6};
        int target=2;
        int low=0;
        int high=a.length-1;
        int mid;
        boolean found=false;
        while(low<=high) {
            mid=low+high/2;
            if(a[mid]==target){
                System.out.println("Found at indes: " + mid);
                found=true;
                break;
            } else if(a[mid] < target) {
                low=mid+1;
            } else {
                high=mid-1;
            }
        }
        System.out.println(low);
    }
}