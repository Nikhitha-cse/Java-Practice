import java.util.*;
public class KbitFlip {
    public static void main(String[] args) {
        int[] a={0,0,0,1,0,1,1,0};
        int k=3;
        int count=0;
        for(int i=0;i<a.length;i++) {
            if(a[i]==0) {
                if(i+k > a.length){
                    count=-1;
                    break;
                }
                for(int j=i;j<i+k;j++) {
                    a[j]=1-a[j];
                }
                count++;
            }
        }
        System.out.println(count);
    }
}