package model2;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.TimeUnit;


class TienPhong{
    public String name,phong,vao,ra;
    public int id, ngay,phu,tien;

    public TienPhong(int id,String name, String phong, String vao, String ra, int phu) {
        this.id =id;
        this.name = chuanHoaTen(name);
        this.phong = phong;
        this.vao = chuanHoans(vao);
        this.ra = chuanHoans(ra);
        this.phu = phu;
    }
    public String toString(){
        return "KH"+ String.format("%02d",id) + " " + name + " " + phong + " " + ngay + " " + tien;
    }

    public String chuanHoaTen(String name){
        name = name.trim().toLowerCase();

        String[] parts = name.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for(String w : parts){
            sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1)).append(" ");
        }
        return sb.toString();
    }

    public String chuanHoans(String ns){
        String[] parts = ns.split("/");
        int d = Integer.parseInt(parts[0]);
        int m = Integer.parseInt(parts[1]);
        int n = Integer.parseInt(parts[2]);
        return String.format("%02d/%02d/%04d", d,m,n);
    }

}
public class J07051 {
    public static void main(String[] args) throws Exception{
        Scanner sc = new Scanner(new File("KHACHHANG.in"));
        int n= Integer.parseInt(sc.nextLine());
        List<TienPhong>  tienPhongs = new ArrayList<>();

        for(int i=0;i<n;i++){
            int id = i+1;
            String name = sc.nextLine();
            String phong = sc.nextLine();
            String vao = sc.nextLine();
            String ra = sc.nextLine();
            int phu = Integer.parseInt(sc.nextLine());
            tienPhongs.add(new TienPhong(id,name,phong,vao,ra,phu));
        }
        for(TienPhong tienPhong : tienPhongs){
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            Date date1 = sdf.parse(tienPhong.vao);
            Date date2= sdf.parse(tienPhong.ra);
            long days = Math.abs(date1.getTime()-date2.getTime());
            tienPhong.ngay = (int) TimeUnit.DAYS.convert(days, TimeUnit.MILLISECONDS) + 1;
            if(tienPhong.phong.charAt(0)=='1'){
                tienPhong.tien = tienPhong.ngay * 25 + tienPhong.phu;
            }
            else if(tienPhong.phong.charAt(0)=='2'){
                tienPhong.tien = tienPhong.ngay * 34+ tienPhong.phu;
            }
            else if(tienPhong.phong.charAt(0)=='3'){
                tienPhong.tien = tienPhong.ngay * 50 + tienPhong.phu;
            }
            else if(tienPhong.phong.charAt(0)=='4'){
                tienPhong.tien = tienPhong.ngay * 80 + tienPhong.phu;
            }
        }

        tienPhongs.sort(new Comparator<TienPhong>() {
            @Override
            public int compare(TienPhong o1, TienPhong o2) {
                return Integer.compare(o2.tien,o1.tien);
            }
        });
        for(TienPhong tienPhong:tienPhongs){
            System.out.println(tienPhong);
        }
    }
}
