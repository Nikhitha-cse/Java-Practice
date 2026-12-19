import java.util.*;
public class MatrixRect {
    public static void main(String[] args) {
        int[][] m={{-1,2,-1,4},{5,-3,2,1},{-2,3,4,-1}};
        int rows=m.length;
        int cols=m[0].length;
        int maxsum=Integer.MIN_VALUE;
        for(int startrow=0;startrow<m.length;startrow++) {
            for(int endrow=startrow;endrow<m.length;endrow++) {
                int[] temp=new int[cols];
                for(int row=startrow;row<=endrow;row++) {
                    for(int col=0;col<cols;col++) {
                        temp[col] = temp[col] + m[row][col];
                    }
                }
                int cursum=0;
                int maxkadane=Integer.MIN_VALUE;
                for(int col=0;col<cols;col++) {
                    cursum=cursum+temp[col];
                    maxkadane=Math.max(maxkadane,cursum);
                    if(cursum<0){
                        cursum=0;
                    }
                }
                maxsum=Math.max(maxsum,maxkadane);
        }
      }
      System.out.println(maxsum);
    }
}