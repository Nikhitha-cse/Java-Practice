import java.util.*;
public class Consecuteones{
    public static void main(String[] args) {
        int[] a={1,1,1,0,0,0,1,1,1,1,0};
        int k=2;
        int left=0;
        int zeros=0;
        int maxlen=0;
        for(int right=0;right<a.length;right++) {
            if(a[right]==0){
                zeros++;
            }
            while(zeros>k) {
                if(a[left]==0){
                    zeros--;
                }
                left++;

            }
            int len=right-left+1;
            maxlen=Math.max(len,maxlen);
        }
        System.out.println(maxlen);
    }
}