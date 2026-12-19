import java.util.*;
public class Distinct {
    public static void main(String[] args) {
        int[] a={1,5,4,2,9,9,9,9};
        int k=3;
        int maxsum=0;
        HashSet<Integer> hs=new HashSet<>();
        int sum=0;
        for(int i=0;i<k;i++) {
            sum=sum+a[i];
            hs.add(a[i]);
        }
        if(hs.size()==k) {
            maxsum=Math.max(maxsum,sum);
        }
        for(int i=k;i<a.length;i++) {
            sum=sum-a[i-k];
            hs.remove(a[i-k]);
            sum=sum+a[i];
            hs.add(a[i]);
            if(hs.size()==k) {
                maxsum=Math.max(maxsum,sum);
            }
        }
        System.out.println(maxsum);

    }
}