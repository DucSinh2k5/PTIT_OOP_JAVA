package model2;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class MonHoc1{
    public String ma,name,hthuc;

    public MonHoc1(String ma, String name, String hthuc) {
        this.ma = ma;
        this.name = name;
        this.hthuc = hthuc;
    }
    public String toString(){
        return ma + " " + name + " " + hthuc;
    }
}
public class J07058 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("MONHOC.in"));
        int n =Integer.parseInt(sc.nextLine());
        List<MonHoc1> monHoc1s = new ArrayList<>();
        for(int i=0;i<n;i++){
            monHoc1s.add(new MonHoc1(sc.nextLine(),sc.nextLine(),sc.nextLine()));
        }
        monHoc1s.sort(new Comparator<MonHoc1>() {
            @Override
            public int compare(MonHoc1 o1, MonHoc1 o2) {
                return o1.ma.compareTo(o2.ma);
            }
        });
        for (MonHoc1 monHoc1 : monHoc1s){
            System.out.println(monHoc1);
        }
    }
}
