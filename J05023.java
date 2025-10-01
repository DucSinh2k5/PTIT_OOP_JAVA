package model2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


class SinhVienTheoKhoa{
    public String ma,name,lop,email;

    public SinhVienTheoKhoa(String ma, String name, String lop, String email) {
        this.ma = ma;
        this.name = name;
        this.lop = lop;
        this.email = email;
    }
    public String toString(){
        return ma + " "+ name + " " + lop + " "  + email;
    }
}

public class J05023 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());

        List<SinhVienTheoKhoa> sinhVienTheoKhoas = new ArrayList<>();

        for(int i=0;i<n;i++){
            String ma = sc.nextLine();
            String name = sc.nextLine();
            String lop = sc.nextLine();
            String email = sc.nextLine();

            sinhVienTheoKhoas.add(new SinhVienTheoKhoa(ma,name,lop,email));

        }
        int q = Integer.parseInt(sc.nextLine());
        for(int i=0;i<q;i++){
            String s = sc.nextLine();
//            String x = String.valueOf(s.charAt(s.length()-2) + s.charAt(s.length()-1));
            StringBuilder sb = new StringBuilder();
            sb.append(s.charAt(s.length()-2));
            sb.append(s.charAt(s.length()-1));
            String x = sb.toString();


            System.out.print("DANH SACH SINH VIEN KHOA " + s + ":\n");

            for(SinhVienTheoKhoa sinhVienTheoKhoa : sinhVienTheoKhoas){
                StringBuilder sb1 = new StringBuilder();
                sb1.append(sinhVienTheoKhoa.lop.charAt(1));
                sb1.append(sinhVienTheoKhoa.lop.charAt(2));

                if(x.contentEquals(sb1)){
                    System.out.println(sinhVienTheoKhoa);
                }
            }
        }
    }
}
