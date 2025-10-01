package model2;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;


class SanPham2{
    public String ma, name;
    public int gia,thang;

    public SanPham2(String ma, String name, int gia, int thang) {
        this.ma = ma;
        this.name = name;
        this.gia = gia;
        this.thang = thang;

    }
    public String toString(){
        return ma + " " + name + " " + gia + " " + thang;
    }
}
public class J07048 {
    public static void main(String[] args) throws Exception{
        Scanner sc = new Scanner(new File("SANPHAM.in"));
        int n = Integer.parseInt(sc.nextLine());
        List<SanPham2> sanPham2s = new ArrayList<>();
        while(n-->0){
            String ma = sc.nextLine();
            String name = sc.nextLine();
            int gia = Integer.parseInt(sc.nextLine());
            int thang = Integer.parseInt(sc.nextLine());

            sanPham2s.add(new SanPham2(ma,name,gia,thang));
        }
        sanPham2s.sort(new Comparator<SanPham2>() {
            @Override
            public int compare(SanPham2 o1, SanPham2 o2) {
                if(o1.gia != o2.gia){
                    return Integer.compare(o2.gia,o1.gia);
                }
                return o1.ma.compareTo(o2.ma);
            }
        });
        for(SanPham2 sanPham2 : sanPham2s){
            System.out.println(sanPham2);
        }
    }
}
