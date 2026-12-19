import java.util.*;
public class Longest{
    public static void main(String[] args) {
        String s="abcdabcbb";
        int maxlen=0;
        HashSet<Character> hs=new HashSet<>();
        int left=0;
        for(int right=0;right<s.length();right++){
            char ch=s.charAt(right);
            while(hs.contains(ch)) {
                hs.remove(s.charAt(left));
                left++;
            }
            hs.add(ch);
            maxlen=Math.max(maxlen,right-left+1);
        }
        System.out.println(maxlen);

    }
}