import java.util.*;
public class Minsize {
    public static void main(String[] args) {
        int[] a={2,3,1,2,4,3};
        int target=7;
        int minlen=Integer.MAX_VALUE;
        int left=0;
        int sum=0;
        for(int right=0;right<a.length;right++) {
            sum=sum+a[right];
            while(sum>=target){
                minlen=Math.min(minlen,right-left+1);
                sum=sum-a[left];
                left++;
            }
        }
        if(minlen==Integer.MAX_VALUE){
            System.out.println(0);
        }else{
            System.out.println(minlen);
        }
    }
}