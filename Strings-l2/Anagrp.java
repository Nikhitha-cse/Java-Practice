import java.util.*;
public class Anagrp {
    public static void main(String[] args) {
        String[] s={"eat","tea","tan","ate","nat","bat"};
        List<List<String>> res=new ArrayList<>();
        Map<String,List<String>> hm=new HashMap<>();
        for(String word:s){
            char[] ch=word.toCharArray();
            Arrays.sort(ch);
            String key=new String(ch);
            if(hm.containsKey(key)){
                hm.get(key).add(word);
            } else {
                List<String> list=new ArrayList<>();
                list.add(word);
                hm.put(key,list);
            }

        }
        res.addAll(hm.values());
        System.out.println(res);

        

    }
}