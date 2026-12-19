import java.util.*;
public class Binarysum {
    public static void main(String[] args) {
        int[] a={1,0,1,0,1};
        int goal=2;
        int left1=0;
        int left2=0;
        int sum1=0;
        int sum2=0;
        int count=0;
        for(int right=0;right<a.length;right++) {
            sum1=sum1+a[right];
            sum2=sum2+a[right];
            while(sum1>goal) {
                sum1=sum1-a[left1];
                left1++;
           }
           while(sum2>=goal){
            sum2=sum2-a[left2];
            left2++;
           }
           int value=left2-left1;
           count=count+value;
        }
        System.out.println(count);
    }
}