import java.util.*;
public class Target {
    public static void main(String[] args) {
        int[] a={2,5,8,12,16,23,38};
        int target=2;
        int low=0;
        int high=a.length-1;
        int mid;
        boolean found=false;
        while(low<=high) {
            mid=(low+high)/2;
            if(a[mid]==target) {
                System.out.println("Target found at index:" + mid);
                found=true;
                break;
            } 
            else if(a[mid] < target) {
                low=mid+1;
            } 
            else {
                  high=mid-1;
            }
        }
            if(found==false) {
                System.out.println(-1);
            }
        }

    }
