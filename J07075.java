package model2;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;


class MonHoc8{
    public String ma,ten;
    public int tc;

    public MonHoc8(String ma, String ten, int tc) {
        this.ma = ma;
        this.ten = ten;
        this.tc = tc;
    }
}

class LichGD1{
    public String ma;
    public int id,ngay,kip;
    public String name,phong;
    public String ten;

    public LichGD1(String ma, int id, int ngay, int kip, String name, String phong) {
        this.ma = ma;
        this.id = id;
        this.ngay = ngay;
        this.kip = kip;
        this.name = name;
        this.phong = phong;
    }
    public String toString(){
        return "HP"+String.format("%03d",id) + " " +ten + " " + ngay + " "+ kip + " " +phong;
    }
}
public class J07075 {
    public static void main(String[] args) throws Exception{
        Scanner sc = new Scanner(new File("MONHOC.in"));
        Scanner sc1 = new Scanner(new File("LICHGD.in"));

        int n = Integer.parseInt(sc.nextLine());
        List<MonHoc8> monHoc7List = new ArrayList<>();

        for(int i=0;i<n;i++){
            monHoc7List.add(new MonHoc8(sc.nextLine(),sc.nextLine(),Integer.parseInt(sc.nextLine())));
        }
        int m = Integer.parseInt(sc1.nextLine());
        List<LichGD1> lichGDS = new ArrayList<>();
        for(int i=0;i<m;i++){
            lichGDS.add(new LichGD1(sc1.nextLine(),i+1,Integer.parseInt(sc1.nextLine()),Integer.parseInt(sc1.nextLine()),sc1.nextLine(),sc1.nextLine()));
        }
        String s = sc1.nextLine();
        String tmp = "";

        System.out.println("LICH GIANG DAY GIANG VIEN " + s +":");
        for(LichGD1 lichGD1 : lichGDS){
            if(lichGD1.name.equals(s)){
                for(MonHoc8 monHoc8 : monHoc7List){
                    if(lichGD1.ma.equals(monHoc8.ma)){
                        lichGD1.ten = monHoc8.ten;
                    }
                }
            }
        }
        lichGDS.sort(new Comparator<LichGD1>() {
            @Override
            public int compare(LichGD1 o1, LichGD1 o2) {
                if(o1.ngay != o2.ngay){
                    return Integer.compare(o1.ngay,o2.ngay);
                }
                return o1.name.compareTo(o2.name);
            }
        });
        for(LichGD1 lichGD1 : lichGDS){
            if(lichGD1.name.equals(s))
             System.out.println(lichGD1);
        }

    }
}
