import java.util.*;
public class Permutation {
    public static void main(String[] args) {
        String s1="ab";
        String s2="eidbaooo";
        int k=s1.length();
        boolean res=false;
        int[] freq1=new int[26];
        int[] freq2=new int[26];
        for(int i=0;i<s1.length();i++) {
            char ch1=s1.charAt(i);
            int index1=ch1-'a';
            freq1[index1]++;
        }
        for(int i=0;i<k;i++) {
            char ch2=s2.charAt(i);
            int index2=ch2-'a';
            freq2[index2]++;
        }
        if(Arrays.equals(freq1,freq2)){
            res=true;
        }
        for(int i=k;i<s2.length();i++) {
            char out=s2.charAt(i-k);
            int index=out-'a';
            freq2[index]--;
            char in=s2.charAt(i);
            index=in-'a';
            freq2[index]++;
        
        if(Arrays.equals(freq1,freq2)){
            res=true;
        }
        }
    System.out.println(res);

    }
}