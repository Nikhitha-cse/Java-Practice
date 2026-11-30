import java.util.*;
public class Unique {
    public static void main(String[] args) {
        String s="swiss";
        char unique=' ';
        int[] freq=new int[26];
        for(int i=0;i<s.length();i++) {
            int index=s.charAt(i)-'a';
            freq[index]++;;
        }
        for(int i=0;i<s.length();i++) {
            int index=s.charAt(i)-'a';
            if(freq[index]==1) {
                unique=s.charAt(i);
                break;
            }
        }
        System.out.println(unique);

    }
}
   
   
  //     char unique=' ';
   //
   //     for(int i=0;i<s.length();i++) {
    //         int count=0;
      //      for(int j=0;j<s.length();j++) {
        //        if(s.charAt(i)==s.charAt(j)) {
            //        count++;
          //      }
        //    }
          //  if(count==1) {
            //    unique=s.charAt(i);
              //  break;
     //       }
       // }
        //System.out.println(unique);
    
