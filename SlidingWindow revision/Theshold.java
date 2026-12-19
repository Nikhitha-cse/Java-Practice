import java.util.*;
public class Theshold {
    public static void main(String[] args) {
        int[] a={2,2,2,2,5,5,5,8};
        int k=3;
        int Threshold=4;
        int count=0;
        int sum=0;
        for(int i=0;i<k;i++) {
            sum=sum+a[i];
        }
        if(sum/k>=Threshold) {
        count++;
        }
        for(int i=k;i<a.length;i++) {
            sum=sum-a[i-k];
            sum=sum+a[i];
            if(sum/k >=Threshold){
                count++;
            }
        }
        System.out.println(count);
    }
}