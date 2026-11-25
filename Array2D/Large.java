import java.util.*;
public class Large {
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
        System.out.println("Row matrix: ");
        for(int i=0;i<n1;i++){
            for(int j=0;j<n2;j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        int large=arr[0][0];
        int small=arr[0][0];
        for(int i=0;i<n1;i++){
            for(int j=0;j<n2;j++){
                if(large < arr[i][j]){
                    large=arr[i][j];
                }
                if(small > arr[i][j]){
                    small=arr[i][j];
                       }
            }
        }
        System.out.println("Largest value is : " + large);
        System.out.println("Smallest value is : " + small);
    }
}
    