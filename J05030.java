package model2;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;


class BangDiem1{
    public int id;
    public String ma,ten,lop;
    public double d1,d2,d3;

    public BangDiem1( String ma, String ten, String lop, double d1, double d2, double d3) {

        this.ma = ma;
        this.ten = ten;
        this.lop = lop;
        this.d1 = d1;
        this.d2 = d2;
        this.d3 = d3;
    }
    public String toString(){
        return ma + " " + ten + " "  + lop + " " + String.format("%.1f",d1) + " " + String.format("%.1f",d2) + " " +String.format("%.1f",d3);
    }
}
public class J05030 {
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
                return o1.ma.compareTo(o2.ma);
            }
        });
        for(BangDiem1 bangDiem1 : bangDiem1s){
            System.out.print((id++)  + " " + bangDiem1 +"\n");
        }
    }
}
