import java.util.*;
public class MaxVowel {
    public static void main(String[] args) {
        String s="leetcode";
        int k=3;
        int count=0;
        for(int i=0;i<k;i++) {
            char ch=s.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') {
                count++;
            }
        }
           int maxcount=count;
            for(int i=k;i<s.length();i++) {
                char ch=s.charAt(i);
                char c=s.charAt(i-k);
                if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'||c=='A'||c=='E'||c=='I'||c=='O'||c=='U') {
                    count--;
                }
                if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') {
                count++;
            }
            maxcount=Math.max(maxcount,count);
           }
           System.out.println(maxcount);

        }
    }
