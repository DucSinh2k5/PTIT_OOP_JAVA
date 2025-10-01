package model2;

import javax.sound.midi.Soundbank;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class BaiTapNhom1{
    public String ma,name,sdt;
    public int id;

    public BaiTapNhom1(String ma, String name, String sdt, int id) {
        this.ma = ma;
        this.name = name;
        this.sdt = sdt;
        this.id = id;
    }
    public String toString(){
        return ma + " " + name + " " + sdt + " " + id + " ";
    }

}


class Nhom1{
    public int tt;
    public String name;

    public Nhom1(int tt,String name) {
        this.tt = tt;
        this.name = name;
    }
    public String toString(){
        return name;
    }
}
public class J06004 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] parts = sc.nextLine().split(" ");

        int n = Integer.parseInt(parts[0]);
        int m = Integer.parseInt(parts[1]);
        List<BaiTapNhom1> baiTapNhomList = new ArrayList<>();
        List<Nhom1> nhoms = new ArrayList<>();
        for(int i=0;i<n;i++){
            String ma =sc.nextLine();
            String name = sc.nextLine();
            String sdt = sc.nextLine();
            int id = Integer.parseInt(sc.nextLine());
            baiTapNhomList.add(new BaiTapNhom1(ma,name,sdt,id));

        }
        for(int i=0;i<m;i++){
            int id = i+1;
            String s = sc.nextLine();
            nhoms.add(new Nhom1(id,s));
        }

        baiTapNhomList.sort(new Comparator<BaiTapNhom1>() {
            @Override
            public int compare(BaiTapNhom1 o1, BaiTapNhom1 o2) {
                return o1.ma.compareTo(o2.ma);
            }
        });
        for(BaiTapNhom1 baiTapNhom1:baiTapNhomList){
            System.out.print(baiTapNhom1);
            System.out.println(nhoms.get(baiTapNhom1.id-1));

        }
    }
}
