package model2;
import java.util.*;
import java.io.*;

public class J07004 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("DATA.in"));
        Map<Integer,Integer> mp = new HashMap<>();
        int[] dem = new int[1000];
        while (sc.hasNext()){
            int n = Integer.parseInt(sc.next());
            dem[n]++;
        }
        for(int i=0;i<1000;i++){
            if(dem[i]!=0){
                System.out.println(i + " "  + dem[i]);
            }
        }
    }
}
