package model2;

import javax.sound.midi.Soundbank;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class BaiTapNhom{
    public String ma,name,sdt;
    public int id;

    public BaiTapNhom(String ma, String name, String sdt, int id) {
        this.ma = ma;
        this.name = name;
        this.sdt = sdt;
        this.id = id;
    }
    public String toString(){
        return ma + " " + name + " " + sdt;
    }

}


class Nhom{
    public int tt;
    public String name;

    public Nhom(int tt,String name) {
        this.tt = tt;
        this.name = name;
    }
    public String toString(){
        return name;
    }
}
public class J06003 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] parts = sc.nextLine().split(" ");

        int n = Integer.parseInt(parts[0]);
        int m = Integer.parseInt(parts[1]);
        List<BaiTapNhom> baiTapNhomList = new ArrayList<>();
        List<Nhom> nhoms = new ArrayList<>();
        for(int i=0;i<n;i++){
            String ma =sc.nextLine();
            String name = sc.nextLine();
            String sdt = sc.nextLine();
            int id = Integer.parseInt(sc.nextLine());
            baiTapNhomList.add(new BaiTapNhom(ma,name,sdt,id));

        }
        for(int i=0;i<m;i++){
            int id = i+1;
            String s = sc.nextLine();
            nhoms.add(new Nhom(id,s));
        }
        int q = Integer.parseInt(sc.nextLine());
        while (q-- > 0){
            int x = Integer.parseInt(sc.nextLine());
            System.out.println("DANH SACH NHOM " + x +":");
            for(BaiTapNhom baiTapNhom : baiTapNhomList){
                if(baiTapNhom.id == x){
                    System.out.println(baiTapNhom);
                }
            }
            System.out.print("Bai tap dang ky: ");
            System.out.println(nhoms.get(x-1));
        }
    }
}
