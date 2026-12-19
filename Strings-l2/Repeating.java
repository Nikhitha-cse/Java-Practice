import java.util.*;
public class Repeating {
    public static void main(String[] args) {
        String s="abcdabcbb";
        int left=0;
        int maxlen=0;
        HashSet<Character> hs=new HashSet<>();
        for(int right=0;right<s.length();right++) {
            char ch=s.charAt(right);
        while(hs.contains(ch)) {
            hs.remove(s.charAt(left));
            left++;
        }
        hs.add(ch);
        int len=right-left+1;
        maxlen=Math.max(maxlen,len);
        }
        System.out.println(maxlen);
    }
}