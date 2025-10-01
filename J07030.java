package model2;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.*;

public class J07030 {

    public static boolean nt(int n){
        if(n<2)return false;
        if(n==2)return true;
        if(n%2==0)return false;
        for(int i =3;i<= Math.sqrt(n);i+=2){
            if(n%i==0)return false;
        }
        return true;
    }

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("DATA1.in"));
        ObjectInputStream ois2 = new ObjectInputStream(new FileInputStream("DATA2.in"));

        List<Integer> list1 = (ArrayList<Integer>) ois.readObject();
        List<Integer> list2 = (ArrayList<Integer>) ois2.readObject();
        Set<Integer> set2 = new HashSet<>(list2);
        Map<Integer,Integer> mp = new TreeMap<>();
        for(Integer x : list1){
            if(nt(x)){
                int y = 1000000 - x;
                if(y > 0 && set2.contains(y) && nt(y) && x < y){
                    mp.put(x, y);
                }
            }
        }
        for(Map.Entry<Integer,Integer> x : mp.entrySet()){
            System.out.println(x.getKey()+ " "+x.getValue());
        }

    }
}
