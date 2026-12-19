import java.util.*;
public class Palindrome {
    public static void main(String[] args) {
        String s="babad";
        String maxlen="";
        int left=i;
        int right=i;
        for(int i=0;i<s.length();i++) {
            left=i;
            right=i;
            while(left>=0 && right<s.length() && s.charAt(left)==s.charAt(right)) {
                int len=right-left+1;
                maxlen=Math.max(maxlen,len);
                left--;
                right++;
            }
            left=i;
            right=i+1;
            while(left>=0 && right<s.length() && s.charAt(left)==s.charAt(right)) {
                int len=right-left+1;
                maxlen=Math.max(maxlen,len);
                left--;
                right++;
            }
        }
        
        System.out.println(maxlen);
        }

    }
