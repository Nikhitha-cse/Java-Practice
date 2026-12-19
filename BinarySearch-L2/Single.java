import java.util.*;
public class Single {
    public static void main(String[] arg) {
        int[] a={1,1,2,3,3,4,4};
        int low=0;
        int high=a.length-1;
        while(low<high) {
            int mid=(low+high)/2;
            if(mid % 2 != 0) {
                mid--;
            }
            if(a[mid]==a[mid+1]){
                low=mid+2;
            } else{
                high=mid;
            }
        }
        System.out.println(a[low]);



    }
}