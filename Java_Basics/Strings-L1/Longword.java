import java.util.*;
public class Longword {
    public static void main(String[] args) {
        String sentence="Live the Life u have by Enjoying";
        String longword="";
        String[] words=sentence.trim().split("\\s+");
        for(int i=0;i<words.length;i++) {
            String curword=words[i];
            if(curword.length() > longword.length()){
                longword=curword;
            }
      }
        System.out.println(longword);
        
    }
}