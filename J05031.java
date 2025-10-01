package model2;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;



public class J05031 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<BangDiem1> bangDiem1s = new ArrayList<>();
        int id = 1;
        for(int i=0;i<n;i++){
            String ma = sc.nextLine();
            String ten = sc.nextLine();
            String lop = sc.nextLine();
            double d1 = Double.parseDouble(sc.nextLine());
            double d2 = Double.parseDouble(sc.nextLine());
            double d3 = Double.parseDouble(sc.nextLine());

            bangDiem1s.add(new BangDiem1(ma,ten,lop,d1,d2,d3));
        }
        bangDiem1s.sort(new Comparator<BangDiem1>() {
            @Override
            public int compare(BangDiem1 o1, BangDiem1 o2) {
                return o1.ten.compareTo(o2.ten);
            }
        });
        for(BangDiem1 bangDiem1 : bangDiem1s){
            System.out.print((id++)  + " " + bangDiem1 +"\n");
        }
    }
}
