import java.util.*;
public class Revboth {
    public static void main(String[] args) {
        String sentence="Java is easy";
        StringBuilder res=new StringBuilder();
        String[] words=sentence.trim().split("\\s+");
        for(int i=words.length-1;i>=0;i--) {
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
            if(i>0) {
                res.append(" ");
            }
        }
        
        String answer=res.toString();
        System.out.println(answer);


    }
}