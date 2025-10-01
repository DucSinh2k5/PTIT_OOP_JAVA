package model2;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class DoanhNghiep2{
    public String ma,ten;
    public int sl;

    public DoanhNghiep2(String ma, String ten, int sl) {
        this.ma = ma;
        this.ten = ten;
        this.sl = sl;
    }
    public String toString(){
        return ma + " " + ten + " " + sl;
    }
}
public class J05029 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<DoanhNghiep2> doanhNghieps = new ArrayList<>();

        for(int i=0;i<n;i++){
            String ma = sc.nextLine();
            String ten = sc.nextLine();
            int sl = Integer.parseInt(sc.nextLine());

            doanhNghieps.add(new DoanhNghiep2(ma,ten,sl));
        }
        doanhNghieps.sort(new Comparator<DoanhNghiep2>() {
            @Override
            public int compare(DoanhNghiep2 o1, DoanhNghiep2 o2) {
                if(o1.sl != o2.sl){
                    return Integer.compare(o2.sl,o1.sl);
                }
                return o1.ma.compareTo(o2.ma);
            }
        });

        int q = sc.nextInt();
        while(q-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            System.out.print("DANH SACH DOANH NGHIEP NHAN TU " + a + " DEN " + b + " SINH VIEN:\n");

            for (DoanhNghiep2 doanhNghiep : doanhNghieps) {
                if(doanhNghiep.sl >= a && doanhNghiep.sl <=b){
                    System.out.println(doanhNghiep);
                }
            }
        }
    }
}
