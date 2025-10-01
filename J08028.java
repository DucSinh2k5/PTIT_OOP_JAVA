//package model2;
//
//import java.util.Scanner;
//import java.util.*;
//
//public class J08028 {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int m = sc.nextInt();
//        int n = sc.nextInt();
//
//        int[] a = new int[n];
//        int[] b = new int[n];
//        for(int i=0;i<n;i++){
//            a[i] = sc.nextInt();
//            b[i] = m - a[i];
//        }
//
//        Stack<Integer> st = new Stack<>();
//        Stack<Integer> st1 =new Stack<>();
//
//        int[] l = new int[n];
//        int[] r = new int[n];
//        int[] l1 = new int[n];
//        int[] r1 = new int[n];
//
//        for(int i=0;i<n;i++){
//                while(!st.empty() && a[st.peek()] >= a[i]){
//                    st.pop();
//                }
//                if(!st.empty()) l[i] = st.peek();
//                else l[i] = -1;
//                st.push(i);
//            }
//
//        st.clear();
//
//        for(int i=n-1;i>=0;i--){
//
//                while(!st.empty() && a[st.peek()] >= a[i]){
//                    st.pop();
//                }
//                if(!st.empty()) r[i] = st.peek();
//                else r[i] = -1;
//                st.push(i);
//            }
//
//       long maxx = -1;
//        for(int i=0;i<n;i++){
//            long width = r[i] - l[i] - 1;
//            long area = a[i] * width;
//            maxx = Math.max(maxx, area);
//        }
//
//        for(int i=0;i<n;i++){
//
//                while(!st1.empty() && b[st1.peek()] >= b[i]){
//                    st1.pop();
//                }
//                if(!st1.empty()) l1[i] = st1.peek();
//                else l1[i] = -1;
//                st1.push(i);
//            }
//
//        st1.clear();
//
//        for(int i=n-1;i>=0;i--){
//
//                while(!st1.empty() && b[st1.peek()] >= b[i]){
//                    st1.pop();
//                }
//                if(!st1.empty()) r1[i] = st1.peek();
//                else r1[i] = -1;
//                st1.push(i);
//            }
//
//        long maxx2=-1;
//        for(int i=0;i<n;i++){
//            long width = r[i] - l[i] - 1;
//            long area = a[i] * width;
//            maxx2 = Math.max(maxx2, area);
//        }
//        System.out.println(Math.max(maxx,maxx2));
//
//    }
//}


package model2;

import java.util.*;

public class J08028 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();

        int[] a = new int[n];
        int[] b = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            b[i] = m - a[i];
        }

        int[] l = new int[n];
        int[] r = new int[n];
        int[] l1 = new int[n];
        int[] r1 = new int[n];

        Stack<Integer> st = new Stack<>();


        for (int i = 0; i < n; i++) {
            while (!st.empty() && a[st.peek()] >= a[i]) {
                st.pop();
            }
            if (!st.empty()) l[i] = st.peek();
            else l[i] = -1;
            st.push(i);
        }

        st.clear();

        for (int i = n - 1; i >= 0; i--) {
            while (!st.empty() && a[st.peek()] >= a[i]) {
                st.pop();
            }
            if (!st.empty()) r[i] = st.peek();
            else r[i] = n;
            st.push(i);
        }

        long maxx = 0;
        for (int i = 0; i < n; i++) {
            long width = r[i] - l[i] - 1;
            long area = 1L * a[i] * width;
            maxx = Math.max(maxx, area);
        }


        st.clear();
        for (int i = 0; i < n; i++) {
            while (!st.empty() && b[st.peek()] >= b[i]) {
                st.pop();
            }
            if (!st.empty()) l1[i] = st.peek();
            else l1[i] = -1;
            st.push(i);
        }

        st.clear();

        for (int i = n - 1; i >= 0; i--) {
            while (!st.empty() && b[st.peek()] >= b[i]) {
                st.pop();
            }
            if (!st.empty()) r1[i] = st.peek();
            else r1[i] = n;
            st.push(i);
        }

        long maxx2 = 0;
        for (int i = 0; i < n; i++) {
            long width = r1[i] - l1[i] - 1;
            long area = 1L * b[i] * width;
            maxx2 = Math.max(maxx2, area);
        }

        System.out.println(Math.max(maxx, maxx2));
    }
}
