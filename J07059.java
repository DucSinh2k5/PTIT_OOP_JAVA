package model2;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.TimeUnit;


class CaThi{
    public int id;
    public String ngay,gio,ca;
    public Date days;
    public int tg;
    public CaThi(int id, String ngay, String gio, String ca) {
        this.id = id;
        this.ngay = ngay;
        this.gio = gio;
        this.ca = ca;
    }



    public String toString(){
        return "C" + String.format("%03d",id) + " " + ngay + " " + gio + " " + ca;
    }

}
public class J07059 {
    public static void main(String[] args)throws  Exception {
        Scanner sc = new Scanner(new File("CATHI.in"));
        int n = Integer.parseInt(sc.nextLine());

        List<CaThi> caThis = new ArrayList<>();
        for(int i=0;i<n;i++){
            int id = i + 1;
            String ngay = sc.nextLine();
            String gio = sc.nextLine();
            String ca = sc.nextLine();
            caThis.add(new CaThi(id,ngay,gio,ca));
        }
        for(CaThi caThi :caThis){
//            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
//
//            Date d1 = sdf.parse("01/01/2025");
//            Date d2 = sdf.parse(caThi.ngay);
//
//            long tinh = Math.abs(d1.getTime()-d2.getTime());
//            caThi.days = TimeUnit.DAYS.convert(tinh, TimeUnit.MILLISECONDS);
//            String[] parts = caThi.gio.split(":");
//           caThi.tg = 1440 - (Integer.parseInt(parts[0]) * 60 + Integer.parseInt(parts[1]));

            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
            caThi.days = sdf.parse(caThi.ngay + " " + caThi.gio);

        }

        caThis.sort(new Comparator<CaThi>() {
            @Override
            public int compare(CaThi o1, CaThi o2) {
                if(o1.days!=o2.days){
                    return o1.days.compareTo(o2.days);
                }
               return o1.ca.compareTo(o2.ca);
            }
        });
        for(CaThi caThi :caThis){
            System.out.println(caThi);
        }

    }
}
