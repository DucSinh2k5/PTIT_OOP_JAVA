package model2;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Stack;

class Pair5<U,V>{
    public U first;
    public V second;

    public Pair5(U first, V second) {
        this.first = first;
        this.second = second;
    }

}

public class JKT014 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int t = sc.nextInt();
        while (t-->0){
            int n = sc.nextInt();
            Stack<Pair5<Integer,Integer>> st = new Stack<>();
            int[] a = new int[n];
            for(int i=0;i<n;i++){
                a[i] = sc.nextInt();
            }
            List<Integer> res = new ArrayList<>();

            for(int i=0;i<n;i++){
                int span =1;
                while(!st.empty() && st.peek().first <= a[i]){
                    span+=st.peek().second;
                    st.pop();
                }
                res.add(span);
                st.push(new Pair5<>(a[i], span));
            }
            for(Integer x : res){
                System.out.print(x+" ");
            }
            System.out.println();
        }
    }
}
