package model2;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;


class TinhTien{
    public String ma,ten;
    public long sl,dongia,ck,tong;

    public TinhTien(String ma, String ten, long sl, long dongia, long ck) {
        this.ma = ma;
        this.ten = ten;
        this.sl = sl;
        this.dongia = dongia;
        this.ck = ck;
    }
    public String toString(){
        return ma + " " + ten + " " + sl + " " + dongia + " " + ck + " " + tong;
    }
}

public class J05012 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<TinhTien> tinhTiens = new ArrayList<>();
        for(int i=0;i<n;i++){
            String ma = sc.nextLine();
            String ten =sc.nextLine();
            long sl = Long.parseLong(sc.nextLine());
            long dongia = Long.parseLong(sc.nextLine());
            long ck = Long.parseLong(sc.nextLine());

            tinhTiens.add(new TinhTien(ma,ten,sl,dongia,ck));
        }

        for(TinhTien tinhTien: tinhTiens){
            tinhTien.tong = tinhTien.sl * tinhTien.dongia - tinhTien.ck;

        }
        tinhTiens.sort(new Comparator<TinhTien>() {
            @Override
            public int compare(TinhTien o1, TinhTien o2) {
                return Long.compare(o2.tong,o1.tong);
            }
        });
        for(TinhTien tinhTien: tinhTiens){
            System.out.println(tinhTien);
        }
    }
}
