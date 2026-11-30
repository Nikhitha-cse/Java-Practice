import java.util.*;
public class Compre {
    public static void main(String[] args) {
        String s="aaabbbccdd";
        StringBuilder res=new StringBuilder();
        int i=0;
        int j=0;
        while(i<s.length()) {
       while(j<s.length() && s.charAt(i)==s.charAt(j)) {
        j++;
       }
        int count=j-i;
        res.append(s.charAt(i));
        res.append(count);
        i=j;
       
    }
    System.out.println(res);


    }
} 