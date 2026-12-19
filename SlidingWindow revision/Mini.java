import java.util.*;
public class Mini {
    public static void main(String[] args) {
        int[] a={2,1,5,2,3,2};
        int target=7;
        int minlen=Integer.MAX_VALUE;
        int length=0;
        int start=0;
        int sum=0;
        for(int i=0;i<a.length;i++) {
            sum=sum+a[i];
            while(sum>=target){
                length=i-start+1;
                minlen=Math.min(minlen,length);
                sum=sum-a[start];
                start++;
            }
        }
        if(minlen==Integer.MAX_VALUE){
        System.out.println(0);
        }else{
            System.out.println(minlen);
        }
        
    }
}