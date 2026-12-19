import java.util.*;
public class Concat {
    public static void main(String[] args) {
        int[] a={5,3};
        int k=4;
        long totalsum=0;
        for(int i=0;i<a.length;i++) {
            totalsum += a[i];
        }
        int repeat=(k==1) ? 1:2;
        long cursum=a[0];
        long maxsum=a[0];
        for(int i=1;i<a.length*repeat;i++) {
            int index=i%a.length;
            int element=a[index];
            cursum=Math.max(cursum+element,element);
            maxsum=Math.max(maxsum,cursum);
        }
        long answer=maxsum;
        if(k>2 && totalsum>0) {
            answer=answer + (long)(k-2)*totalsum;
        }
        answer=((answer%10000000007L)+10000000007L)%10000000007L;
        System.out.println(answer);
    }
}