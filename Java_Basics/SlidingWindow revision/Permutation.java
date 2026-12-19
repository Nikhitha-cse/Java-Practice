import java.util.*;
public class Permutation {
    public static void main(String[] args) {
        String s1="ab";
        String s2="eidaooo";
        boolean res=false;
        int n=s1.length();
        Map<Character,Integer> hm1=new HashMap<>();
        for(int i=0;i<n;i++) {
            char ch=s1.charAt(i);
            hm1.put(ch,hm1.getOrDefault(ch,0)+1);
        }
        Map<Character,Integer> hm2=new HashMap<>();
        for(int i=0;i<n;i++) {
            char ch1=s2.charAt(i);
            hm2.put(ch1,hm2.getOrDefault(ch1,0)+1);
            }
            if(hm1.equals(hm2)){
                res=true;
            }
            for(int i=n;i<s2.length();i++) {
                char out=s2.charAt(i-n);
               
                    hm2.put(out,hm2.get(out)-1);
                
                if(hm2.get(out)==0){
                    hm2.remove(out);
                }
                char in=s2.charAt(i);
                hm2.put(in,hm2.getOrDefault(in,0)+1);

                if(hm1.equals(hm2)){
                    res= true;
                    break;
                }
            }
            System.out.println(res);


    }
}