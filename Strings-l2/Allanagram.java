import java.util.*;
public class Allanagram {
    public static void main(String[] args) {
        String s="cbaebabacd";
        String p="abc";
        int k=p.length();
        List<Integer> res=new ArrayList<>();
        Map<Character,Integer> phm=new HashMap<>();
        for(int i=0;i<p.length();i++) {
            char ch=p.charAt(i);
            phm.put(ch,phm.getOrDefault(ch,0)+1);
        }
        Map<Character,Integer> shm=new HashMap<>();
        for(int i=0;i<k;i++) {
            char ch=p.charAt(i);
            shm.put(ch,shm.getOrDefault(ch,0)+1);
        }
        if(phm.equals(shm)) {
            res.add(0);
        }
        
        for(int i=k;i<s.length();i++) {
            char out=s.charAt(i-k);
            shm.put(out,shm.get(out)-1);

            if(shm.get(out)==0){
                shm.remove(out);
            }
            char in=s.charAt(i);
            shm.put(in,shm.getOrDefault(in,0)+1);

            if(shm.equals(phm)){
                res.add(i-k+1);
            }
        }
        System.out.println(res);
    }
}