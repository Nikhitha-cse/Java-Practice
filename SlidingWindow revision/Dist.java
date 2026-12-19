import java.util.*;
public class Dist {
    public static void main(String[] args) {
        int[] a={1,2,1,3,4,2,3};
        int k=3;
        HashMap<Integer,Integer> hm=new HashMap<>();
        int sum=0;
        int maxsum=0;
        for(int i=0;i<k;i++){
            sum=sum+a[i];
            hm.put(a[i],hm.getOrDefault(a[i],0)+1);
            if(hm.size()==k)
            maxsum=Math.max(maxsum,sum);
        }
        for(int i=k;i<a.length;i++) {
            sum=sum-a[i-k];
            hm.put(a[i-k],hm.getOrDefault(a[i-k],0)-1);
            if(hm.get(a[i-k])==0) {
                hm.remove(a[i-k]);
            }
            sum=sum+a[i];
            hm.put(a[i],hm.getOrDefault(a[i],0)+1);

            if(hm.size()==k) {
                maxsum=Math.max(maxsum,sum);
            }
        }
             System.out.println(maxsum);
   }
}