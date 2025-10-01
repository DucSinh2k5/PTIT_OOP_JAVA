package model2;

import java.util.*;
import java.util.Scanner;
import java.util.Vector;


class Pair2<U, V> {
    public U first;
    public V second;

    public Pair2(U first, V second) {
        this.first = first;
        this.second = second;
    }
}

public class J02105 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] a = new int[n][n];

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                a[i][j] = sc.nextInt();
            }
        }
        List<Pair2<Integer,Integer>> v= new ArrayList<>();

        for(int i=0;i<n;i++){
            List<Integer> x = new ArrayList<>();
            for(int j=0;j<n;j++){
                if(a[i][j]==1){
                    x.add(j+1);
                }
            }
            System.out.print("List(" + (i+1) + ") " + "= " );
            for(int k =0;k<x.size();k++){
                System.out.print(x.get(k) + " ");
            }
            System.out.println();
        }

    }
}
