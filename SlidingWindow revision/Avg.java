import java.util.*;
public class Avg {
    public static void main(String[] args) {
        int[] a={1,3,2,6,4,5};
        int k=3;
        double[] res=new double[a.length-k+1];
        int sum=0;
        for(int i=0;i<k;i++) {
            sum=sum+a[i];
        }
        double avg=(double)sum/k;
        res[0]=avg;

        for(int i=k;i<a.length;i++) {
            sum=sum-a[i-k]+a[i];
           avg=(double)sum/k;
           res[i-k+1]=avg;
        }
        System.out.println(Arrays.toString(res));


    }
}