package model2;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;

class DanhSach{
    public String name;
    public int id;

    public DanhSach(int id,String name) {
        this.id = id;
        this.name = name;
    }

}


class Phim{
    public String ma,ngay,ten,name;
    public int id,sl,tg;

    public Phim(int id,String ma, String ngay, String ten, int sl) {
        this.id = id;
        this.ma = ma;
        this.ngay = ngay;
        this.ten = ten;
        this.sl = sl;
        this.tg = tinh();
    }
    public String toString(){
        return "P"+String.format("%03d",id) +" " + name + " " + ngay + " " + ten + " " + sl;
    }
    public int tinh() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        try {
            Date d1 = sdf.parse(ngay);
            Date d2 = sdf.parse("01/01/2025");

            long diffInMillis = Math.abs(d1.getTime() - d2.getTime());
            long days = TimeUnit.DAYS.convert(diffInMillis, TimeUnit.MILLISECONDS);
            return (int) days;
        } catch (ParseException e) {
            e.printStackTrace();
            return -1;
        }
    }
}

public class PYKT076 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] tmp1 = sc.nextLine().split(" ");
        int n = Integer.parseInt(tmp1[0]);
        int m = Integer.parseInt(tmp1[1]);
        List<DanhSach> danhSaches = new ArrayList<>();
        for(int i=0;i<n;i++){
            danhSaches.add(new DanhSach(i+1,sc.nextLine()));
        }

        List<Phim> phims = new ArrayList<>();
        for(int i=0;i<m;i++){
            phims.add(new Phim(i+1,sc.nextLine(),sc.nextLine(),sc.nextLine(),Integer.parseInt(sc.nextLine())));
        }

        for(Phim phim : phims){
            int tmp =Integer.parseInt(phim.ma.substring(2));
            for(DanhSach danhSach : danhSaches){
                if(danhSach.id == tmp){
                    phim.name = danhSach.name;
                }
            }
        }
//        for(Phim phim: phims){
//            System.out.println(phim);
//        }
        phims.sort(new Comparator<Phim>() {
            @Override
            public int compare(Phim o1, Phim o2) {
                if(o1.tg != o2.tg){
                    return Integer.compare(o2.tg,o1.tg);
                }
                if(!o1.name.equals(o2.name)){
                    return o1.name.compareTo(o2.name);
                }
                return Integer.compare(o2.sl,o1.sl);
            }
        });
        for(Phim phim : phims){
            System.out.println(phim);
        }
    }
}
