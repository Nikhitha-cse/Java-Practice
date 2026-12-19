import java.util.*;
public class ProductMin {
    public staticvoid main(String[] args) {
        int[] a={1,2,3,2};
        int n=a.length;
        int[] prefix=new int[n+1];
        for(int i=0;i<n;i++) {
            prefix[i+1]=prefix[i]+a[i];
        }
            int[] left=new int[n];
            stack<Integer> st=new stack<>();
               for(int i=0;i<n;i++) {
                while(!st.isEmpty() && a[st.peek()] >= a[i]) {
                    st.pop();
                }
                if(st.isEmpty()) {
                    left[i]=-1;
                } else{
                    left[i]=st.peek();
                }
                st.push(i);
            }
            int[] right=new int[n];
            st.clear();
            for(int i=n-1;i>=0;i--) {
                while(!st.isEmpty() && a[st.peek()] >= a[i]) {
                    st.pop();
                }
                if(st.isEmpty()) {
                    right[i]=n;
                } else {
                    right[i]=st.peek();
                }
                st.push(i);
            }
            long maxprod=0;
            for(inti=0;i<n;i++) {
                int l=left[i] +1;
                int r=right[i]-1;
                long sum=prefix[r+1]-prefix[l];
                long curprod=sum*a[i];
                maxprod=Math.max(maxprod,curprod);
            }
            System.out.println(maxprod);
    }
}

