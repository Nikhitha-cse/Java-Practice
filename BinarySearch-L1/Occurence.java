import java.util.*;
public class Occurence{
    public static void main(String[] args) {
      int[] a= {2,4,4,4,4,6,8,10};
      int target=4;
      int low=0;
      int high=a.length-1;
      int mid;
      int first=-1;
      while(low<=high) {
        mid=(low+high)/2;
        if(a[mid]==target) {
            first=mid;
            high=mid-1;
        }
        else if(a[mid]<target) {
            low=mid+1;
        } else{
            high=mid-1;
        }
      }
      low=0;
      high=a.length-1;
      int last=-1;
      while(low<=high){
        mid=(low+high)/2;
        if(a[mid]==target) {
            last=mid;
            low=mid+1;
        } else if(a[mid]<target) {
            low=mid+1;
        } else{
            high=mid-1;
        }
      }
      int count=last-first+1;
      System.out.println(count);


    }
}
