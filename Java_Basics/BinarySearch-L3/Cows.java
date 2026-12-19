import java.util.*;
public class Cows {
    public static void main(String[] args) {
        int[] a={1,2,4,8,9};
        int k=3;
        Arrays.sort(a);
        int low=1;
        int high=a[a.length-1]-a[0];
        while(low<=high) {
            int mid=low+(high-low)/2;
            int count=1;
            int last=a[0];
            for(int i=1;i<a.length;i++) {
                if(a[i]-last >= mid) {
                    count++;
                    last=a[i];
                }
            }
            if(count>=k) {
                low=mid+1;
            } else{
                high=mid-1;
            }
        }
        System.out.println(high);
    }
}