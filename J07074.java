package model2;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;


class MonHoc7{
    public String ma,ten;
    public int tc;

    public MonHoc7(String ma, String ten, int tc) {
        this.ma = ma;
        this.ten = ten;
        this.tc = tc;
    }
}

class LichGD{
    public String ma;
    public int id,ngay,kip;
    public String name,phong;


    public LichGD(String ma, int id, int ngay, int kip, String name, String phong) {
        this.ma = ma;
        this.id = id;
        this.ngay = ngay;
        this.kip = kip;
        this.name = name;
        this.phong = phong;
    }
    public String toString(){
        return "HP"+String.format("%03d",id) + " " + ngay + " " + kip + " " + name+ " " +phong;
    }
}
public class J07074 {
    public static void main(String[] args) throws Exception{
        Scanner sc = new Scanner(new File("MONHOC.in"));
        Scanner sc1 = new Scanner(new File("LICHGD.in"));

        int n = Integer.parseInt(sc.nextLine());
        List<MonHoc7> monHoc7List = new ArrayList<>();

        for(int i=0;i<n;i++){
            monHoc7List.add(new MonHoc7(sc.nextLine(),sc.nextLine(),Integer.parseInt(sc.nextLine())));
        }
        int m = Integer.parseInt(sc1.nextLine());
        List<LichGD> lichGDS = new ArrayList<>();
        for(int i=0;i<m;i++){
            lichGDS.add(new LichGD(sc1.nextLine(),i+1,Integer.parseInt(sc1.nextLine()),Integer.parseInt(sc1.nextLine()),sc1.nextLine(),sc1.nextLine()));
        }
        String s = sc1.nextLine();
        String tmp = "";

        for(MonHoc7 monHoc7 : monHoc7List){
            if(monHoc7.ma.equals(s)){
                tmp = monHoc7.ten;
            }
        }
        lichGDS.sort(new Comparator<LichGD>() {
            @Override
            public int compare(LichGD o1, LichGD o2) {
                return Integer.compare(o1.ngay,o2.ngay);
            }
        });
        System.out.println("LICH GIANG DAY MON "+tmp +":");
        for(LichGD lichGD : lichGDS){
            if(lichGD.ma.equals(s)){
                System.out.println(lichGD);
            }
        }
    }
}
