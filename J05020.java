package model2;

import model1.SinhVien2;

import java.util.*;

class SinhVien4{
    public String ma,name,lop,email;

    public SinhVien4(String ma, String name, String lop, String email) {
        this.ma = ma;
        this.name = name;
        this.lop = lop;
        this.email = email;
    }

    public String toString(){
        return ma +" " + name + " " + lop + " " + email;
    }
}

public class J05020 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<SinhVien4> sinhVien4s = new ArrayList<>();
        for(int i=0;i<n;i++){
            String ma = sc.nextLine();
            String name = sc.nextLine();
            String lop = sc.nextLine();
            String email = sc.nextLine();

            sinhVien4s.add(new SinhVien4(ma,name,lop,email));
        }
        sinhVien4s.sort(new Comparator<SinhVien4>() {
            @Override
            public int compare(SinhVien4 o1, SinhVien4 o2) {
                if(!Objects.equals(o1.lop, o2.lop)){
                    return o1.lop.compareTo(o2.lop);
                }
                return o1.ma.compareTo(o2.ma);
            }
        });

        for(SinhVien4 sinhVien4:sinhVien4s){
            System.out.println(sinhVien4);
        }
    }
}
