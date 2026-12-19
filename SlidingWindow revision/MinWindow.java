import java.util.*;
public class MinWindow {
    public static void main(String[] args) {
        String s="abcdebdde";
        String t="bde";
        int n=s.length();
        int m=t.length();
        int minlen=Integer.MAX_VALUE;
        int start=-1;
        int i=0;
        int j=0;
        while(s.length() > 0) {
            if(s.charAt(i) == t.charAt(j))
        }
    }
}