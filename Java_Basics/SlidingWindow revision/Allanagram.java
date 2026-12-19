import java.util.*;
public class Allanagram {
    public static void main(String[] args) {
        String s="cbaebabacd";
        String p="abc";
        int k=p.length();
        List<Integer> l=new ArrayList<>();
        Map<Character,Integer> phm=new HashMap<>();
        for(int i=0;i<k;i++) {
            char ch=p.charAt(i);
            phm.put(ch,phm.getOrDefault(ch,0)+1);
        }
        Map<Character,Integer> shm=new HashMap<>();
        for(int i=0;i<k;i++) {
            char ch1=s.charAt(i);
            shm.put(ch1,shm.getOrDefault(ch1,0)+1);
        }
        if(phm.equals(shm)){
            l.add(0);
        }
        for(int i=k;i<s.length();i++) {
            char out=s.charAt(i-k);
            if(shm.containsKey(out)){
            shm.put(out,shm.getOrDefault(out,0)-1);
            }
        if(shm.get(out)==0){
            shm.remove(out);
        }
        char in=s.charAt(i);
        shm.put(in,shm.getOrDefault(in,0)+1);
        
        if(phm.equals(shm)){
            l.add(i-k+1);
        }
        }
        System.out.println(l);
    }
}