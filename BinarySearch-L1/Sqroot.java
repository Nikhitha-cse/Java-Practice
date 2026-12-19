import java.util.*;
public class Sqroot {
    public static void main(String[] args) {
        int n=25;
        int low=1;
        int high=n;
        int ans=0;
        int mid;
        while(low<=high) {
            mid=(low+high)/2;
            if((mid*mid)==n) {
                ans=mid;
                break;
            } else if (mid*mid > n) {
                high=mid-1;
            } else{
                low=mid+1;
            }
        }
        System.out.println(ans);
    }
}