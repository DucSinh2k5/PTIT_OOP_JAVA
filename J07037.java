package model2;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class DoanhNghiep1{
    public String ma,ten;
    public int sl;

    public DoanhNghiep1(String ma, String ten, int sl) {
        this.ma = ma;
        this.ten = ten;
        this.sl = sl;
    }
    public String toString(){
        return ma + " " + ten + " " + sl;
    }
}
public class J07037{
    public static void main(String[] args) throws  Exception{

        Scanner sc = new Scanner(new File("DN.in"));
        int n = Integer.parseInt(sc.nextLine());
        List<DoanhNghiep1> doanhNghieps = new ArrayList<>();

        for(int i=0;i<n;i++){
            String ma = sc.nextLine();
            String ten = sc.nextLine();
            int sl = Integer.parseInt(sc.nextLine());

            doanhNghieps.add(new DoanhNghiep1(ma,ten,sl));
        }
        doanhNghieps.sort(new Comparator<DoanhNghiep1>() {
            @Override
            public int compare(DoanhNghiep1 o1, DoanhNghiep1 o2) {
                return o1.ma.compareTo(o2.ma);
            }
        });

        for(DoanhNghiep1 doanhNghiep : doanhNghieps){
            System.out.println(doanhNghiep);
        }
    }
}
