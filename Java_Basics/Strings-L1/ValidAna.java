import java.util.*;
public class ValidAna {
    public static void main(String[] args) {
        String s="silent";
        String t="listen";
        boolean res=true;
        Map<Character,Integer> hm= new HashMap<>();
        for(int i=0;i<s.length();i++) {
            char ch=s.charAt(i);
            if(hm.containsKey(ch)) {
                hm.put(ch,hm.getOrDefault(ch,0)+1);
            }
        }
        for(int i=0;i<t.length();i++) {
            char c=t.charAt(i);
            if(!hm.containsKey(c)){
               res=false;
            } else{
                hm.put(c,hm.get(c)-1);
                if(hm.get(c)==0){
                    hm.remove(c);
                }
            }
        }
        if(hm.isEmpty()) {
            res=true;
        } else{
            res=false;
        }
        System.out.println(res);
    }
}