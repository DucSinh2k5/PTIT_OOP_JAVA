package model2;

import java.util.*;

public class J08022 {
    public static void main(String[] args) {
        Scanner sc  =new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            int[] a = new int[n];
            for(int i=0;i<n;i++){
                a[i]=sc.nextInt();

            }
            Stack<Integer> st = new Stack<>();
            int[] res = new int[n];

            for(int i= n-1;i>=0;i--){
                while( !st.empty() && st.peek() <= a[i]){
                    st.pop();
                }
                if(!st.empty() && st.peek() > a[i]){
                    res[i] = st.peek();
                }
                else res[i]=-1;
                st.push(a[i]);
            }

            for(int x :res){
                System.out.print(x + " ");
            }
            System.out.println();
        }
    }
}
