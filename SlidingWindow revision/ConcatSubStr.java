import java.util.*;
public class ConcatSubStr {
    public static void main(String[] args) {
        String s="catdogdogcat";
        String[] words={"cat","dog"};
        int wordlen=words[0].length();
        int totallen=wordlen*words.length;
        Map<String,Integer> hm1=new HashMap<>();
        for(int i=0;i<words.length;i++) {
             String word=words[i];
             hm1.put(word,hm1.getOrDefault(word,0)+1);
        }
        List<Integer> res=new ArrayList<>();
        Map<String,Integer> hm2=new HashMap<>();
        for(int i=0;i<=s.length()-totallen;i++) {
            String sub=s.substring(i,i+totallen);
            hm2.clear();
            boolean valid=true;
            for(int j=0;j<totallen;j=j+wordlen) {
                String word=sub.substring(j,j+wordlen);
                if(hm1.containsKey(word)) {
                    hm2.put(word,hm2.getOrDefault(word,0)+1);
                
                if(hm2.get(word)>hm1.get(word)) {
                    valid=false;
                    break;
                }
              }  else  {
                    valid=false;
                    break;
                }
            }
            if(valid && hm1.equals(hm2)){
                res.add(i);
            }
        }
        System.out.println(res);
        
    }
}
