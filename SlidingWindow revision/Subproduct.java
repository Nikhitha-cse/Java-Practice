import java.util.*;
public class Subproduct {
    public static void main(String[] args) {
        int[] a={10,5,2,6};
        int k=100;
        int count=0;
        int left=0;
        int prod=1;
        for(int right=0;right<a.length;right++) {
           prod=prod*a[right];
           while(prod >= k){
            prod=prod/a[left];
            left++;
           }
           int len=right-left+1;
           count=count+len;
        }
        System.out.println(count);
    }
}