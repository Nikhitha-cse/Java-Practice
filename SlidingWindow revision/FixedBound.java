import java.util.*;
public class FixedBound {
    public static void main(String[] args) {
        int[] a={1,3,5,2,7,5};
        int mink=1;
        int maxk=5;
        long count=0;
        int lastmin=-1;
        int lastmax=-1;
        int lastinvalid=-1;
        for(int i=0;i<a.length;i++) {
            if(a[i] < mink || a[i]>maxk) {
                lastinvalid=i;
            } 
             if(a[i]==mink) {
                lastmin=i;
            } 
            if(a[i]==maxk){
                lastmax=i;
            }
            int valid=Math.min(lastmin,lastmax)-lastinvalid;
            count=count+Math.max(0,valid);
        }
        System.out.println(count);
    }
}