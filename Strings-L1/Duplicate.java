import java.util.*;
public class Duplicate {
    public static void main(String[] args) {
        String s="programming";
        StringBuilder res=new StringBuilder();
        Set<Character> hs=new HashSet<>();
        for(int i=0;i<s.length();i++) {
            char ch=s.charAt(i);
            if(hs.contains(ch)) {
            continue;
            }else{
                hs.add(ch);
                res.append(ch);
            }
        }
        String answer=res.toString();
        
        System.out.println(answer);
    }
}