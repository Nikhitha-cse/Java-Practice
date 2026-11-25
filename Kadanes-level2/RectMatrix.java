import java.util.*;
public class RectMatrix {
    public static void main(String[] args) {
        int[][] matrix={{1,2,-1,-4},{-8,-3,4,2},{3,8,10,1},{-4,-1,1,7}};
        int rows=matrix.length;
        int cols=matrix[0].length;
        int maxsum=Integer.MIN_VALUE;
        for(int startrow=0;startrow<rows;startrow++) {
            for(int endrow=startrow;endrow<rows;endrow++) {
                for(int startcol=0;startcol<cols;startcol++) {
                    for(int endcol=startcol;endcol<cols;endcol++) {
                        int sum=0;
                        for(int r=startrow;r<=endrow;r++) {
                            for(int c=startcol;c<=endcol;c++) {
                                sum=sum+matrix[r][c];
                            }
                        }
                        maxsum=Math.max(maxsum,sum);
                    }
                }
            }
        }
        System.out.println(maxsum);

    }
}