package model2;

import java.util.*;


class TienLuong6{
    public String name,chuc;
    public int ma,ln,luong,tamung,pc, ngay, tien;

    public TienLuong6(int ma,String name, String chuc, int ln, int ngay) {
        this.ma=ma;
        this.name = name;
        this.chuc = chuc;
        this.ln = ln;
        this.ngay = ngay;
    }

    public String toString(){
        return "NV" + String.format("%02d",ma) + " " + name + " " +  pc + " " + luong + " " + tamung  + " " + tien;
    }
}
public class J05045 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<TienLuong6> tienLuongList = new ArrayList<>();
        int n = Integer.parseInt(sc.nextLine());

        for(int i=0;i<n;i++){
            int id = i + 1;
            String name =sc.nextLine();
            String cv = sc.nextLine();
            int ln = Integer.parseInt(sc.nextLine());
            int ngay = Integer.parseInt(sc.nextLine());


            tienLuongList.add(new TienLuong6(id,name,cv,ln,ngay));


        }
        int s=0;

        for(TienLuong6 tienLuong : tienLuongList){
            tienLuong.luong = tienLuong.ln * tienLuong.ngay;

            if(tienLuong.chuc.equals("GD")){
                tienLuong.pc = 500;
            }
            else if(tienLuong.chuc.equals("PGD")){
                tienLuong.pc = 400;
            }
            else if(tienLuong.chuc.equals("TP")){
                tienLuong.pc = 300;
            }
            else if(tienLuong.chuc.equals("KT")){
                tienLuong.pc = 250;
            }
            else tienLuong.pc = 100;
            if((tienLuong.pc + tienLuong.luong * 2)/3 < 25000){
                double val = (tienLuong.pc + tienLuong.luong * 2) / 3.0;
                tienLuong.tamung = (int) (Math.round(val / 1000.0) * 1000);
            }
            else tienLuong.tamung = 25000;
            tienLuong.tien = tienLuong.luong - tienLuong.tamung + tienLuong.pc;
            s+=tienLuong.tien;
        }

        tienLuongList.sort(new Comparator<TienLuong6>() {
            @Override
            public int compare(TienLuong6 o1, TienLuong6 o2) {
               if((o1.luong + o1.pc) !=(o2.luong + o2.pc)){
                   return Integer.compare(o2.luong + o2.pc,o1.luong + o1.pc);
               }
               return Integer.compare(o1.ma,o2.ma);
            }
        });

        for(TienLuong6 tienLuong : tienLuongList){
            System.out.println(tienLuong);
        }

    }
}
