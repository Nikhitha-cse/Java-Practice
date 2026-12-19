import java.util.*;
public class Fruits {
    public static void main(String[] args) {
        int[] fruits={1,2,3,2,2};
        int left=0;
        int maxlen=0;
        Map<Integer,Integer> hm=new HashMap<>();
        for(int right=0;right<fruits.length;right++) {
            int fruit=fruits[right];
            hm.put(fruit,hm.getOrDefault(fruit,0)+1);
            while(hm.size() > 2){
                int lf=fruits[left];
                hm.put(lf,hm.get(lf)-1);
            
            if(hm.get(lf)==0){
                hm.remove(lf);
            }
            left++;
            }
            int len=right-left+1;
            maxlen=Math.max(maxlen,len);
        }
        System.out.println(maxlen);

    }
}