import java.util.*;
public class Splice {
    public static void main(String[] args) {
        int[] n1={20,40,30,50};
        int[] n2={30,10,60,20};
        int sum1=0;
        int sum2=0;
        for(int i=0;i<n1.length;i++) {
            sum1=sum1+n1[i];
        }
        for(int j=0;j<n2.length;j++) {
            sum2=sum2+n2[j];
        }
        int score=Math.max(sum1,sum2);
        
        int[] differ=new int[n1.length];
        for(int i=0;i<n1.length;i++) {
            differ[i]=n2[i]-n1[i];
        }
        int cursum=differ[0];
        int maxdiffer=differ[0];
        for(int i=1;i<differ.length;i++) {
            cursum=Math.max(cursum+differ[i],differ[i]);
            maxdiffer=Math.max(maxdiffer,cursum);
        }
        int newsum1=sum1+maxdiffer;

        int[] revdiffer=new int[n1.length];
        for(int i=0;i<n1.length;i++) {
            revdiffer[i]=n1[i]-n2[i];
        }
        int cursum2=revdiffer[0];
        int maxdiffer2=revdiffer[0];
        for(int i=1;i<revdiffer.length;i++) {
            cursum2=Math.max(cursum2+revdiffer[i],revdiffer[i]);
            maxdiffer2=Math.max(maxdiffer2,cursum2);
        }
        int newsum2=sum2+maxdiffer2;

        int answer=Math.max(score,Math.max(newsum1,newsum2));
        System.out.println(answer);
        
    }
}