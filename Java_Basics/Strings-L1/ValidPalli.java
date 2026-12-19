import java.util.*;
public class ValidPalli {
    public static void main(String[] args) {
        String s="hello";
        char[] c=s.toCharArray();
        boolean res=true;
        int left=0;
        int right=c.length-1;
        while(left<right) {
            if(c[left] != c[right]) {
                  res=false;
                  break;
            } 
            left++;
            right--;
        }
        System.out.println(res);

    }
}