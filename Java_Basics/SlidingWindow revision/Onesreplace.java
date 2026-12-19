import java.util.*;
public class Onesreplace {
    public static void main(String[] args) {
        int[] a={1,0,1,0,0,0,1,1,1,1,0};
        int k=2;
        int left=0;
        int maxlen=0;
        int zc=0;
        for(int right=0;right<a.length;right++) {
            if(a[right]==0){
                zc++;
            }
            while(zc >k) {
             if(a[left]==0){
                zc--;
             }
             left++;
            }
            int len=right-left+1;
            maxlen=Math.max(maxlen,len);
        }
        System.out.println(maxlen);
    }
}