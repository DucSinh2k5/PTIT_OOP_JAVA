package model2;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.*;

public class J07029 {

    public static boolean nt(int n){
        if(n<2)return false;
        if(n==2)return true;
        if(n%2==0)return false;
        for(int i =3;i<= Math.sqrt(n);i+=2){
            if(n%i==0)return false;
        }
        return true;
    }
    public static void main(String[] args)throws IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("DATA.in"));
        List<Integer> list = (ArrayList<Integer>) ois.readObject();

        list.sort(new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return Integer.compare(o2,o1);
            }
        });
        int[] dem = new int[1000001];
        for(Integer i : list){
            if(nt(i)){
                dem[i]++;
            }
        }
        int c=0;
        for(int i=dem.length-1;i>=0 && c<10;i--){
            if(dem[i]>0){
                System.out.println(i + " " + dem[i]);
                c++;
            }
        }
    }
}
