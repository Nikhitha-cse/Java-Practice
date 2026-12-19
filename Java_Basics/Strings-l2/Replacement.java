import java.util.*;
public class Replacement {
    public static void main(String[] args) {
        String s="aababba";
        int k=1;
        int left=0;
        int maxlen=0;
        int maxfreq=0;
        HashMap<Character,Integer> hm=new HashMap<>();
        for(int right=0;right<s.length();right++) {
            char ch=s.charAt(right);
            hm.put(ch,hm.getOrDefault(ch,0)+1);
            int curfreq=hm.get(ch);
            maxfreq=Math.max(maxfreq,curfreq);
            while((right-left+1)-maxfreq > k){
                hm.remove(s.charAt(left));
                left++;
            }
            int curlen=right-left+1;
            maxlen=Math.max(maxlen,curlen);
        }
        System.out.println(maxlen);

    }
}