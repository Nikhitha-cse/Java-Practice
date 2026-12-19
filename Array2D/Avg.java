import java.util.*;
public class Avg {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n1=sc.nextInt();
        int n2=sc.nextInt();
        int[][] arr=new int[n1][n2];

        for(int i=0;i<n1;i++){
            for(int j=0;j<n2;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println("matrix is: ");
        for(int i=0;i<n1;i++){
            for(int j=0;j<n2;j++){
                System.out.print(arr[i][j] + " ");
            }
        System.out.println();
        }

        double Tsum=0;
        int Tnum=n1 * n2;
        double avg=0;
        for(int i=0;i<n1;i++){
            for(int j=0;j<n2;j++){
                Tsum=Tsum+arr[i][j];
            }
        }
        avg=Tsum / Tnum;
        System.out.print(avg);
     }
}