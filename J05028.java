package model2;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class DoanhNghiep{
    public String ma,ten;
    public int sl;

    public DoanhNghiep(String ma, String ten, int sl) {
        this.ma = ma;
        this.ten = ten;
        this.sl = sl;
    }
    public String toString(){
        return ma + " " + ten + " " + sl;
    }
}
public class J05028 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<DoanhNghiep> doanhNghieps = new ArrayList<>();

        for(int i=0;i<n;i++){
            String ma = sc.nextLine();
            String ten = sc.nextLine();
            int sl = Integer.parseInt(sc.nextLine());

            doanhNghieps.add(new DoanhNghiep(ma,ten,sl));
        }
        doanhNghieps.sort(new Comparator<DoanhNghiep>() {
            @Override
            public int compare(DoanhNghiep o1, DoanhNghiep o2) {
                if(o1.sl != o2.sl){
                    return Integer.compare(o2.sl,o1.sl);
                }
                return o1.ma.compareTo(o2.ma);
            }
        });

        for(DoanhNghiep doanhNghiep : doanhNghieps){
            System.out.println(doanhNghiep);
        }
    }
}
