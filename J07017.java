package model2;


import java.util.*;
import java.io.*;


class Pair<U,V>{
    public U first;
    public V second;

    public Pair(U first, V second) {
        this.first = first;
        this.second = second;
    }
    private boolean isPrimeNumber(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public boolean isPrime() {
        if (first instanceof Integer && second instanceof Integer) {
            return isPrimeNumber((Integer) first) && isPrimeNumber((Integer) second);
        }
        return false;
    }
    public String toString(){
        return first + " " + second;
    }


}

public class J07017 {

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(new File("DATA.in"));
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            boolean check = false;
            for(int i = 2; i <= 2*Math.sqrt(n); i++){
                Pair<Integer, Integer> p = new Pair<>(i, n-i);
                if(p.isPrime()){
                    System.out.println(p);
                    check = true;
                    break;
                }
            }
            if(!check) System.out.println(-1);
        }
    }
}
