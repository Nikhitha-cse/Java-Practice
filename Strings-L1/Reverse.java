import java.util.*;
public class Reverse{
    public static void main(String[] args) {
        String s="nikki";
        char[] a=s.toCharArray();
        int left=0;
        int right=a.length-1;
        while(left<right){
        char temp=a[left];
        a[left]=a[right];
        a[right]=temp;
        left++;
        right--;
        }
        System.out.println(new String(a));
        
    }
}


//String s="hello";
//String rev="";
//for(int i=s.length()-1;i>=0;i--) {
  //  rev=rev+s.charAt(i);
//}
//System.out.println(rev);


