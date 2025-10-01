//package model2;
//
//import java.util.Scanner;
//import java.util.*;
//
//public class J08023 {
//    public static void main(String[] args) {
//        Scanner sc= new Scanner(System.in);
//        int  t= sc.nextInt();
//        while(t-- > 0){
//            int n = sc.nextInt();
//            long[] a = new long[n];
//            for(int i=0;i<n;i++){
//                a[i] = sc.nextInt();
//            }
//            Stack<Long> st = new Stack<>();
//            long[] l = new long[n];
//            long[] r = new long[n];
//
//            for(long i=0;i<n;i++){
//                if(i==0) l[(int) i] = -1;
//                else{
//                    while(!st.empty() && a[Math.toIntExact(st.peek())] >= a[(int)i]){
//                        st.pop();
//                    }
//                    if(!st.empty()) l[(int)i] = st.peek();
//                    else l[(int)i]=-1;
//                    st.push(i);
//                }
//            }
//            Stack<Long> st1 = new Stack<>();
//            for(long i=n-1;i>=0;i--){
//                if(i==n-1) r[(int)i] = -1;
//                else{
//                    while(!st1.empty() && a[Math.toIntExact(st1.peek())] >= a[(int)i]){
//                        st1.pop();
//                    }
//                    if(!st1.empty()) r[(int)i] =  st1.peek();
//                    else r[(int)i]=n;
//                    st1.push(i);
//                }
//            }
//
//            long maxx = -1;
//            for(int i=0;i<n;i++){
//                maxx =Math.max(maxx,(long)a[i] * (r[i]-l[i] - 1));
//            }
//            System.out.println(maxx);
//        }
//    }
//}


package model2;

import java.util.*;

public class J08023 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int  t= sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            long[] a = new long[n];
            for(int i=0;i<n;i++){
                a[i] = sc.nextLong();
            }

            int[] l = new int[n];
            int[] r = new int[n];
            Stack<Integer> st = new Stack<>();


            for(int i=0;i<n;i++){
                while(!st.empty() && a[st.peek()] >= a[i]){
                    st.pop();
                }
                if(!st.empty()) l[i] = st.peek();
                else l[i] = -1;
                st.push(i);
            }

            st.clear();


            for(int i=n-1;i>=0;i--){
                while(!st.empty() && a[st.peek()] >= a[i]){
                    st.pop();
                }
                if(!st.empty()) r[i] = st.peek();
                else r[i] = n;
                st.push(i);
            }

            long maxx = 0;
            for(int i=0;i<n;i++){
                long width = r[i] - l[i] - 1;
                long area = a[i] * width;
                maxx = Math.max(maxx, area);
            }
            System.out.println(maxx);
        }
    }
}
