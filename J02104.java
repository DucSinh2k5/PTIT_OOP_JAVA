package model2;

import java.util.*;
import java.util.Scanner;
import java.util.Vector;


class Pair1<U, V> {
    public U first;
    public V second;

    public Pair1(U first, V second) {
        this.first = first;
        this.second = second;
    }
}

public class J02104 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] a = new int[n][n];

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                a[i][j] = sc.nextInt();
            }
        }
        List<Pair1<Integer,Integer>> v= new ArrayList<>();

        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                if(a[i][j]==1){
                    v.add(new Pair1<>(i+1,j+1));
                }
            }
        }
        for(Pair1<Integer,Integer> x : v){
            System.out.print("("+x.first + ","+x.second +")\n");
        }
    }
}
