import java.util.*;
public class Occurence {
    public static void main(String[] args) {
        String s="cbaebabacd";
        String p="abc";
        int k=p.length();
        int count=0;
        Map<Character,Integer> phm=new HashMap<>();
        for(int i=0;i<k;i++) {
            char ch=p.charAt(i);
            phm.put(ch,phm.getOrDefault(ch,0) + 1);
        }
        Map<Character,Integer> shm=new HashMap<>();
        for(int i=0;i<k;i++) {
            char ch1=s.charAt(i);
            shm.put(ch1,shm.getOrDefault(ch1,0)+1);
        }
        if(phm.equals(shm)){
            count++;
        }
        for(int i=k;i<s.length();i++) {
            char ch2=s.charAt(i-k);
            if(shm.containsKey(ch2)) {
                shm.put(ch2,shm.get(ch2)-1);
            }
            if(shm.get(ch2)==0) {
                shm.remove(ch2);
            }
            char ich=s.charAt(i);
            shm.put(ich,shm.getOrDefault(ich,0)+1);

        
        if(phm.equals(shm)){
            count++;
        }
        }
        System.out.println(count);
    }
}