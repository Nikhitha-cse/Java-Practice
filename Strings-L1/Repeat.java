import java.util.*;
public class Repeat{
    public static void main(String[] args) {
        String s="progamin";
        char repeat=' ';
        Set<Character> hs=new HashSet<>();
        for(int i=0;i<s.length();i++) {
            char ch=s.charAt(i);
            if(hs.contains(ch)) {
                repeat=ch;
                break;
            }else{
                hs.add(ch);
            }
        }
        if(repeat != ' '){
            System.out.println(repeat);
        } else{
            System.out.println("No repeated character");
        }
    }
}