import java.util.*;
public class Repeated {
    public static void main(String[] args) {
        String s="abce";
        char repeat=' ';
        int[] freq=new int[26];
        for(int i=0;i<s.length();i++) {
            char ch=s.charAt(i);
            int index=ch-'a';
            freq[index]++;
        }
        for(int i=0;i<s.length();i++) {
            char c=s.charAt(i);
            int index=c-'a';
            if(freq[index] > 1) {
                repeat=s.charAt(i);
                break;
            }else{
                System.out.println("No repeated charcater");
            }
        }
        System.out.println(repeat);
        
    }
}