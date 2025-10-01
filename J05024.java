package model2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


class SinhVienTheoNganh{
    public String ma,name,lop,email;

    public SinhVienTheoNganh(String ma, String name, String lop, String email) {
        this.ma = ma;
        this.name = name;
        this.lop = lop;
        this.email = email;
    }
    public String toString(){
        return ma + " "+ name + " " + lop + " "  + email;
    }
}

public class J05024 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());

        List<SinhVienTheoNganh> Sinhvientheonganhs = new ArrayList<>();

        for(int i=0;i<n;i++){
            String ma = sc.nextLine();
            String name = sc.nextLine();
            String lop = sc.nextLine();
            String email = sc.nextLine();

            Sinhvientheonganhs.add(new SinhVienTheoNganh(ma,name,lop,email));

        }
        int q = Integer.parseInt(sc.nextLine());
        while (q-- > 0) {
            String s = sc.nextLine().trim();

            String[] parts = s.split("\\s+");
            StringBuilder sb = new StringBuilder();
            for (String p : parts) {
                sb.append(Character.toUpperCase(p.charAt(0)));
            }
            String x = sb.toString();

            System.out.println("DANH SACH SINH VIEN NGANH " + s.toUpperCase() + ":");

            for (SinhVienTheoNganh sv : Sinhvientheonganhs) {
                String maNganh = sv.ma.substring(5, 7);
                if (maNganh.equals(x)) {
                    if ((x.equals("CN") || x.equals("AT")) && sv.lop.charAt(0) == 'E') continue;
                    System.out.println(sv);
                }
            }
        }
    }
}