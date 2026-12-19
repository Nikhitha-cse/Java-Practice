import java.util.*;
public class Minwin {
    public static void main(String[] args) {
        String s="ADOBECODEBANC";
        String t="ABC";
        Map<Character,Integer> hm=new HashMap<>();
        for(int i=0;i<t.length();i++) {
            char ch=t.charAt(i);
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }
        int left=0;
        int minlen=Integer.MAX_VALUE;
        int si=0;
        int formed=0;
        int required=hm.size();
        Map<Character,Integer> wm=new HashMap<>();
        for(int right=0;right<s.length();right++) {
            char c=s.charAt(right);
            wm.put(c,wm.getOrDefault(c,0)+1);
            if(hm.containsKey(c) && wm.get(c).equals(hm.get(c))) {
                formed++;
             }
            while(formed==required) {
                int len=right-left+1;
                minlen=Math.min(minlen,len);
                si=left;
            
                    char out=s.charAt(left);
                    wm.put(out,wm.get(out)-1);
                    if(hm.containsKey(out) && wm.get(out)<hm.get(out)){
                        formed--;
                    }
                    left++;
                }
            }
           if(minlen==Integer.MAX_VALUE) {
            System.out.println("");
           } else{
            System.out.println(s.substring(si,si+minlen));
           }

    }
}