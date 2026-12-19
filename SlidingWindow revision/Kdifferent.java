import java.util.*;
public class Kdifferent {
    public static void main(String[] args) {
        int[] a={1,2,1,2,3};
        int k=2;
        int count1=0;
        int left=0;
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int right=0;right<a.length-1;right++) {
            hm.put(a[right],hm.getOrDefault(a[right],0)+1);
            while(hm.size() > k) {
                hm.put(a[left],hm.get(a[left])-1);
            
            if(hm.get(a[left])==0) {
                hm.remove(a[left]);
            }
                left++;
            }
            count1=count1+right-left+1;
        }
        left=0;
        int count2=0;
       hm.clear();
       
        for(int right=0;right<a.length;right++) {
            hm.put(a[right],hm.getOrDefault(a[right],0)+1);
            while(hm.size() > k) {
                hm.put(a[left],hm.get(a[left])-1);
            
            if(hm.get(a[left])==0) {
                hm.remove(a[left]);
            }
                left++;
             }
             count2=count2+right-left+1;
        }
             int res=count1-count2;
             System.out.println(res);
    
}
}