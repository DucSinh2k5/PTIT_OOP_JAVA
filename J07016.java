package model2;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;


public class J07016 {

    public static boolean nt(int n){
        if(n<2) return false;
        if(n==2)return true;
        if(n%2==0)return false;
        for(int i=3;i<=Math.sqrt(n);i+=2){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) throws Exception, IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("DATA1.in"));
        ObjectInputStream ois2 = new ObjectInputStream(new FileInputStream("DATA2.in"));

        List<Integer> list1 = (ArrayList<Integer>) ois.readObject();
        List<Integer> list2 = (ArrayList<Integer>) ois2.readObject();

        Map<Integer,Integer> mp = new TreeMap<>();
        Map<Integer,Integer> mp2 = new TreeMap<>();
        for(Integer x : list1){
            if(nt(x)){
                mp.put(x, mp.getOrDefault(x,0)+1);
            }
        }

        for(Integer x : list2){
            if(nt(x)){
                mp2.put(x, mp2.getOrDefault(x,0)+1);
            }
        }
        for(Map.Entry<Integer,Integer> x : mp2.entrySet()){
            if(mp.containsKey(x.getKey())){
                System.out.println(x.getKey() + " " + mp.get(x.getKey()) + " " + mp2.get(x.getKey()));
            }
        }



    }
}
