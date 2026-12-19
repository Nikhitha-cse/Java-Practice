import java.util.*;
public class Insertion {
    public static void main(String[] args) {
        int[] a={10,20,30,40,50,60};
        int target=35;
        int low=0;
        int high=a.length-1;
        int mid;
        while(low<=high) {
            mid=(low+high)/2;
            if(a[mid] == target){
                System.out.println("Index: " + mid);
                return;
            } else if(a[mid]<target) {
                low=mid+1;
            } else{
                high=mid-1;
            }
        }
        System.out.println(low);
    }
}