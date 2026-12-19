import java.util.*;
public class Bananas {
    public static void main(String[] args) {
        int[] a={3,6,7,11};
        int h=8;
        int low=1;
        int high=0;
        for(int i=0;i<a.length;i++) {
            high=Math.max(a[i],high);
        }
        while(low<=high) {
            int mid=low+(high-low)/2;
            int total=0;
            for(int i=0;i<a.length;i++) {
                total=total+(int)Math.ceil((double)a[i]/mid);
            }
            if(total<=h) {
                high=mid-1;
            } else{
                low=mid+1;
            }
        }
        System.out.println(low);
    }
}