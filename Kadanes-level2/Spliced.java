import java.util.*;
public class Spliced {
    public static void main(String[] args) {
        int[] n1={60,60,60};
        int[] n2={10,90,10};
        int maxsum=0;
        int sum1=0;
        int sum2=0;
        for(int i=0;i<n1.length;i++) {
            sum1=sum1+n1[i];
        }
        for(int j=0;j<n2.length;j++) {
            sum2=sum2+n2[j];
        }
        maxsum=Math.max(sum1,sum2);
        for(int i=0;i<n1.length;i++) {
            for(int j=i;j<n1.length;j++) {
                int differ=0;
                for(int k=i;k<=j;k++) {
                    differ=differ+n2[k]-n1[k];
                }
                int newsum1=sum1+differ;
                int newsum2=sum2-differ;
                maxsum=Math.max(maxsum,Math.max(newsum1,newsum2));
            }
        }
        System.out.println(maxsum);


    }
}