package model2;
import java.util.*;
import java.io.*;

public class J07007 {
    public static void main(String[] args) throws Exception{
        Scanner sc = new Scanner(new File("VANBAN.in"));

        Set<String> se = new TreeSet<>();

        while (sc.hasNext()){
            String s = sc.next();
            s =s.toLowerCase();
            se.add(s);
        }
        for(String x : se){
            System.out.println(x);
        }
    }
}
