package model2;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;


class MonHoc2{
    public String ma,name,tc,off,onl;

    public MonHoc2(String ma, String name, String tc, String off, String onl) {
        this.ma = ma;
        this.name = name;
        this.tc = tc;
        this.off = off;
        this.onl = onl;
    }
    public String toString(){
        return ma + " " + name + " " + tc + " " + off + " " + onl;
    }
}
public class J07073 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("MONHOC.in"));
        int n =Integer.parseInt(sc.nextLine());

        List<MonHoc2> monHoc2List = new ArrayList<>();

        while(n-- > 0){
            monHoc2List.add(new MonHoc2(sc.nextLine(),sc.nextLine(),sc.nextLine(),sc.nextLine(),sc.nextLine()));
        }
     //   String[] parts1 = "code.ptit.edu.vn".split(".");
     //   System.out.println(parts1[0]);
        monHoc2List.sort(new Comparator<MonHoc2>() {
            @Override
            public int compare(MonHoc2 o1, MonHoc2 o2) {
                return o1.ma.compareTo(o2.ma);
            }
        });
        for(MonHoc2 monHoc2 : monHoc2List){

            if(monHoc2.onl.equals("Truc tuyen")){
                  System.out.println(monHoc2);
            }
            else {
                String[] parts = monHoc2.onl.split("\\.");
                int kq = 0;
                for (int i = 0; i < parts.length; i++) {
                    if (parts[i].equals("ptit")) {
                        kq = i;
                    }
                }
                if (parts[kq].equals("ptit") && parts[kq + 1].equals("edu") && parts[kq + 2].equals("vn") && kq + 2 == parts.length - 1) {
                    System.out.println(monHoc2);
                }
            }
        }
    }
}
