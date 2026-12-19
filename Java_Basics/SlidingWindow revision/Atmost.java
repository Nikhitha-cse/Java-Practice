import java.util.*;
public class Atmost {
    public static void main(String[] args) {
        String s="eceba";
        int k=2;
        int maxlen=0;
        int left=0;
        HashMap<Character,Integer> hm=new HashMap<>();
        for(int right=0;right<s.length();right++) {
            char ch=s.charAt(right);
            hm.put(ch,hm.getOrDefault(ch,0)+1);
            while(hm.size()>k) {
                char out=s.charAt(left);
                hm.put(out,hm.get(out)-1);

                if(hm.get(out)==0){
                    hm.remove(out);
                }
                left++;
            }
            maxlen=Math.max(maxlen,right-left+1);
        }
        System.out.println(maxlen);

    }
}