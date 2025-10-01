package model2;


import java.io.*;
import java.util.*;
class IntSet {
    private Set<Integer> se;

    public IntSet(int[] a) {
        se = new TreeSet<>();
        for (int x : a) {
            se.add(x);
        }
    }

    public IntSet union(IntSet other) {
        Set<Integer> tmp = new TreeSet<>(this.se);
        tmp.addAll(other.se);
        IntSet res = new IntSet(new int[0]);
        res.se = tmp;
        return res;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int x : se) {
            sb.append(x).append(" ");
        }
        return sb.toString().trim();
    }
    public IntSet intersection(IntSet other){
        Set<Integer> tmp = new TreeSet<>(this.se);
        Set<Integer> tmp2 = new TreeSet<>(other.se);
        Set<Integer> tmp3 = new TreeSet<>();
        IntSet res = new IntSet(new int[0]);
        List<Integer> list = new ArrayList<>();
        for(Integer x : tmp){
            if(tmp2.contains(x)){
               tmp3.add(x);
            }
        }
        res.se = tmp3;
        return res;
    }

}

public class J07009 {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(new File("DATA.in"));
        int n = sc.nextInt(), m = sc.nextInt(), a[] = new int[n], b[] = new int[m];
        for(int i = 0; i<n; i++) a[i] = sc.nextInt();
        for(int i = 0; i<m; i++) b[i] = sc.nextInt();
        IntSet s1 = new IntSet(a);
        IntSet s2 = new IntSet(b);
        IntSet s3 = s1.intersection(s2);
        System.out.println(s3);
    }
}
