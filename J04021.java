package model2;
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

}

public class J04021 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt(), a[] = new int[n], b[] = new int[m];
        for(int i = 0; i<n; i++) a[i] = sc.nextInt();
        for(int i = 0; i<m; i++) b[i] = sc.nextInt();
        IntSet s1 = new IntSet(a);
        IntSet s2 = new IntSet(b);
        IntSet s3 = s1.union(s2);
        System.out.println(s3);
    }
}
