import java.util.*;
public class Negative {
    public static void main(String[] args) {
        int[] a={12,-1,-7,8,-15,30,16,28};
        int k=3;
        int[] res=new int[a.length -k +1];
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<a.length;i++) {
            if(a[i] < 0) {
                q.add(i);
            }
            if(!q.isEmpty() && q.peek() < i-k+1){
                q.poll();
            }
            if(i >= k-1) {
                if(!q.isEmpty()) {
                    res[i-k+1]=a[q.peek()];
                } else{
                    res[i-k+1]=0;
                }
            }

        }
        System.out.println(Arrays.toString(res));
    }
}
