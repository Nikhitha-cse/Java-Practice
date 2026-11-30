import java.util.*;
public class Wordsrev {
    public static void main(String[] args) {
        String sentence="Welcome to Bengalore";
        StringBuilder res=new StringBuilder();
        String[] words=sentence.trim().split("\\s+");
        for(int i=words.length-1;i>=0;i--) {
            res.append(words[i]);
            if(i>0) {
                res.append(" ");
            }
        }
        String answer=res.toString();
        System.out.println(answer);

    }
}