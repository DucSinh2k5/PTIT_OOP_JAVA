package model2;

import java.io.IOException;
import java.io.*;
import java.util.*;
public class J07015 {

    public static boolean nt(int n){
        if(n==2)return true;
        if(n<2)return false;
        if(n%2==0)return false;
        for(int i=3;i<=Math.sqrt(n);i+=2){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) throws IOException, ClassNotFoundException {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream("SONGUYEN.in"));
            List<Integer> list = (ArrayList<Integer>) ois.readObject();

            int[] dem = new int[10000];

            for(Integer i : list){
                if(nt(i)){
                    dem[i]++;
                }
            }
            for(int i=0;i<10000;i++){
                if(dem[i]>0){
                    System.out.println(i + " " + dem[i]);
                }
            }

    }
}
