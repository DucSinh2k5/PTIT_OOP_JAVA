package model2;

import java.util.*;

class Pair3 {
    int first, second;
    public Pair3(int first, int second) {
        this.first = first;
        this.second = second;
    }
}

public class J02009 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Vector<Pair3> v = new Vector<>();

        for (int i = 0; i < n; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            v.add(new Pair3(a, b));
        }

        v.sort(Comparator.comparingInt(p -> p.first));
        int t = v.get(0).first;
        t+=v.get(0).second;
        for (int i=1;i<n;i++) {
            if(v.get(i).first > t){
                t+=v.get(i).first-t;
            }
            t+=v.get(i).second;
        }
        System.out.println(t);

    }
}
