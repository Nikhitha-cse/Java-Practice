import java.util.*;
public class Nicesubarr {
    public static void main(String[] args) {
        int[] a={1,1,2,1,1};
        int k=3;
        int oc=0;
        int count=0;
        Map<Integer,Integer> hm=new HashMap<>();
        hm.put(0,1);
        for(int i=0;i<a.length;i++) {
              if(a[i] % 2 != 0){
                oc++;
              }
              int remain=oc-k;
              if(hm.containsKey(remain)){
                count=count+hm.get(remain);
              }
            hm.put(oc,hm.getOrDefault(oc,0)+1);
        }
        System.out.println(count);
    }
}