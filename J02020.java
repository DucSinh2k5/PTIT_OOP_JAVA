    package model2;

    import java.util.Scanner;
    import java.util.*;

    public class J02020 {

        static Vector<Vector<Integer>> res = new Vector<>();
        public static void backtrack(int[] a, Vector<Integer> v, int idx, int k){
            if(v.size()==k) {
                res.add(new Vector<>(v));
                return;

            }
            if(v.size()>k){
                return;
            }

            for(int i = idx;i<a.length;i++){
                v.add(a[i]);
                backtrack(a,v,i+1,k);
                v.remove(v.size()-1);
            }

        }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int k =sc.nextInt();

            int[] a = new int[n];
            for(int i=0;i<n;i++){
                a[i] = i+1;
            }

            Vector<Integer> v =new Vector<>();
            backtrack(a,v,0,k);
            int c=0;
            for(Vector<Integer> x : res){
                for( int i=0;i<x.size();i++){
                    System.out.print(x.get(i)+" ");
                }
                c++;
                System.out.println();
            }
            System.out.println("Tong cong co " + c + " to hop");
        }
    }
