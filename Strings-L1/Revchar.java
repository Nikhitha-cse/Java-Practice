import java.util.*;
public class Revchar {
    public static void main(String[] args) {
        String s="Hello World Programming";
        StringBuilder res=new StringBuilder();
        String[] words=s.trim().split("\\s+");
        for(int i=0;i<words.length;i++) {
            String word=words[i];
            char[] ch=word.toCharArray();
            int left=0;
            int right=ch.length-1;
            while(left<right) {
                char temp=ch[left];
                ch[left]=ch[right];
                ch[right]=temp;
                left++;
                right--;
            }
            String revword=new String(ch);
            res.append(revword);
            if(i<words.length-1) {
                res.append(" ");
            }
        }
        String answer=res.toString();
        System.out.println(answer);
    }
}