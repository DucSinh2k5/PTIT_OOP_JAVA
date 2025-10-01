package model2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


class SinhVienTheoLop{
    public String ma,name,lop,email;

    public SinhVienTheoLop(String ma, String name, String lop, String email) {
        this.ma = ma;
        this.name = name;
        this.lop = lop;
        this.email = email;
    }
    public String toString(){
        return ma + " "+ name + " " + lop + " "  + email;
    }
}

public class J05022 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());

        List<SinhVienTheoLop> sinhVienTheoLops = new ArrayList<>();

        for(int i=0;i<n;i++){
            String ma = sc.nextLine();
            String name = sc.nextLine();
            String lop = sc.nextLine();
            String email = sc.nextLine();

            sinhVienTheoLops.add(new SinhVienTheoLop(ma,name,lop,email));

        }
        int q = Integer.parseInt(sc.nextLine());
        for(int i=0;i<q;i++){
            String s= sc.nextLine();
            System.out.print("DANH SACH SINH VIEN LOP " + s + ":\n");
            for(SinhVienTheoLop sinhVienTheoLop : sinhVienTheoLops){
                if(sinhVienTheoLop.lop.equals(s)){
                    System.out.println(sinhVienTheoLop);
                }
            }
        }
    }
}
