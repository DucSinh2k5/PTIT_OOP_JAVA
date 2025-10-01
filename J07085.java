package model2;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class J07085
{
    public static int sum(String s){
        int n = s.length();
        int t =0;
        for(int i=0;i<n;i++){
            t+=s.charAt(i)-'0';
        }
        return t;
    }
    public static void main(String[] args)throws IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("DATA.in"));
        List<String> list = (ArrayList<String>) ois.readObject();


        for(String x : list){

            StringBuilder sb =new StringBuilder();
            for(int i=0;i<x.length();i++){
                if(!(x.charAt(i) >= 'A' && x.charAt(i)<='Z' ) && !(x.charAt(i) >= 'a' && x.charAt(i)<='z')){
                    sb.append(x.charAt(i));
                }
            }

            String tinh = sb.toString();

            int kq = 0;
            while (kq < tinh.length() && tinh.charAt(kq) == '0') {
                kq++;
            }
            if (kq == tinh.length()) {
                tinh = "0";
            } else {
                tinh = tinh.substring(kq);
            }

            System.out.println(tinh + " " + sum(tinh));
    }
}
    }
