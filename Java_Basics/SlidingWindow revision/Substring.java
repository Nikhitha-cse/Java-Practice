import java.util.*;
public class Substring {
    public static void main(String[] args) {
        String s="barfoothefoobarman";
        String[] words={"foo","bar"};
        List<Integer> res=new ArrayList<>();
        int wordlen=words[0].length();
        int totalen=wordlen*wordlen;
        Map<String,Integer> hm1=new HashMap<>();
        for(int i=0;i<words.length;i++) {
            hm1.put(words[i],hm1.getOrDefault(words[i],0)+1);
        }
        Map<String,Integer> hm2=new HashMap<>();
        for(int i=0;i<=s.length()-totalen;i++) {
            String sub=s.substring(i,i+totalen);
            hm2.clear();
            boolean valid=true;
            for(int j=0;j<totalen;j+=wordlen) {
                String s1=s.substring(j,j+wordlen);
                if(hm1.containsKey(s1)) {
                    hm2.put(s1,hm2.getOrDefault(s1,0)+1);
                    if(hm2.get(s1)>hm1.get(s1)){
                        valid=false;
                        break;
                    }
                } else {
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