import java.util.*;
public class Occur {
    public static void main(String[] args) {
        String s="forxxorfxdofr";
        String p="for";
        int n=p.length();
        int[] freq=new int[26];
        for(int i=0;i<n;i++) {
            char ch=p.charAt(i);
            int index=ch-'a';
            freq[index]++;
        }
             int[] window=new int[26];
             for(int i=0;i<n;i++) {
                char ch=s.charAt(i);
                int index=ch-'a';
                window[index]++;
             }
             int count=0;
             if(Arrays.equals(freq,window)) {
                count++;
             }
    
             for(int i=n;i<s.length();i++) {
                char ch1=s.charAt(i-n);
                int index1=ch1-'a';
                window[index1]--;
                char c=s.charAt(i);
                int index2=c-'a';
                window[index2]++;
                if(Arrays.equals(freq,window)){
                    count++;
                }

             }
             System.out.println(count);




    }
}