import java.util.*;
public class Missing {
    public static void main(String[] args) {
        int[] a={1,2,4,5,6};
        int low=0;
        int high=a.length-1;
        int mid;
        while(low<=high) {
            mid=(low+high)/2;
            if(a[mid]==mid+1){
                low=mid+1;
            } else{
                high=mid-1;
            }
        }
        int missing=low+1;
        System.out.println("Missing no: " + missing);
    }
}