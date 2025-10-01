package model2;

import javax.script.ScriptContext;
import java.util.Scanner;
import java.util.Vector;

import static java.lang.Math.max;

public class J02034 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        int[] dem = new int[1000];
        int maxx = -1;
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
            maxx = max(a[i],maxx);
            dem[a[i]]++;
        }
        Vector<Integer> v = new Vector<>();
        for(int i=1;i<=maxx;i++){
            if(dem[i]==0){
                v.add(i);
            }
        }
        if(v.size()>=1) {
            for (int i = 0; i < v.size(); i++) {
                System.out.println(v.get(i));
            }
        }else System.out.println("Excellent!");
    }
}
