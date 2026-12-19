import java.util.*;
public class Search {
    public static void main(String[] args) {
        int[] a={10,3,40,20,50,80,70};
        int target=50;
        int index=-1;
        int low=0;
        int high=a.length-1;
        int mid;
        while(low<=high) {
            mid=(low+high)/2;
            if(a[mid]==target){
               index=mid;
               break;
            } else if(mid>low && a[mid-1]==target) {
                index=mid-1;
                break;
            } else if(mid<high && a[mid+1]==target){
                index=mid+1;
                break;
            }
            else if(a[mid]<target) {
                high=mid-2;
            } else {
                low=mid+2;
            }
        }
        System.out.println(index);
    }
}