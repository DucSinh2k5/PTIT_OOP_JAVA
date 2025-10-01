package model2;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;


class SinhVien5{
    public String ma,name,lop,email;

    public SinhVien5(String ma, String name, String lop, String email) {
        this.ma = ma;
        this.name = chuanHoaTen(name);
        this.lop = lop;
        this.email = email;
    }


    public String chuanHoaTen(String name){
        name = name.trim().toLowerCase();
        String[] parts = name.split("\\s+");
        StringBuilder sb =new StringBuilder();

        for(String w : parts){
            sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1)).append(" ");
        }
        return sb.toString();

    }
    public String toString()
    {
        return ma + " " + name + " " + lop + " " + email;
    }
}
public class J07033
{
    public static void main(String[] args)  throws Exception{
        Scanner sc = new Scanner(new File("SINHVIEN.in"));

        int n = Integer.parseInt(sc.nextLine());
        List<SinhVien5> sinhVien5s = new ArrayList<>();
        for(int i=0;i<n;i++){
            String ma = sc.nextLine();
            String name = sc.nextLine();
            String lop = sc.nextLine();
            String email = sc.nextLine();

            sinhVien5s.add(new SinhVien5(ma,name,lop,email));

        }
        sinhVien5s.sort(new Comparator<SinhVien5>() {
            @Override
            public int compare(SinhVien5 o1, SinhVien5 o2) {
                return o1.ma.compareTo(o2.ma);
            }
        });
        for (SinhVien5 sinhVien5 : sinhVien5s){
            System.out.println(sinhVien5);
        }
    }

}
