package model2;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class TienDien
{
    public String name, ma;
    public int id, vao,ra,trong,vuot,tong,VAT;

    public TienDien(int id,String name, String ma, int vao, int ra) {
        this.id = id;
        this.name = chuanhoaTen(name);
        this.ma = ma;
        this.vao = vao;
        this.ra = ra;
    }
    public String chuanhoaTen(String name){
        name = name.trim().toLowerCase();
        String[] parts = name.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for(String w :parts){
            sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1)).append(" ");
        }
        return sb.toString().trim();
    }
    public String toString(){
        return "KH" + String.format("%02d",id) + " " + name + " " + trong + " " + vuot + " " + VAT + " " + tong;
    }
}
public class J07056 {
    public static void main(String[] args) throws Exception{
        Scanner sc = new Scanner(new File("KHACHHANG.in"));
        int n =Integer.parseInt(sc.nextLine());
        List<TienDien> tienDiens = new ArrayList<>();

        for(int i=0;i<n;i++){
            int id = i+1;
            String name = sc.nextLine();
            String[] parts = sc.nextLine().split(" ");
            String ma = parts[0];
            int vao = Integer.parseInt(parts[1]);
            int ra = Integer.parseInt(parts[2]);
            tienDiens.add(new TienDien(id,name,ma,vao,ra));
        }

        for(TienDien tienDien : tienDiens){
            int hieu = tienDien.ra - tienDien.vao;
            if(tienDien.ma.equals("A")){
                if(hieu < 100){
                    tienDien.trong = hieu * 450;
                }
                else  if(hieu > 100){
                    tienDien.trong = 100 * 450;
                    tienDien.vuot = (hieu - 100) * 1000;
                }
                else tienDien.vuot = 0;
                tienDien.VAT = (int) (tienDien.vuot * 0.05);
            }
            else  if(tienDien.ma.equals("B")){
                if(hieu < 500){
                    tienDien.trong = hieu * 450;
                }
                else  if(hieu > 500){
                    tienDien.trong = 500 * 450;
                    tienDien.vuot = (hieu - 500) * 1000;
                }
                else tienDien.vuot = 0;
                tienDien.VAT = (int) (tienDien.vuot * 0.05);
            }
            else  if(tienDien.ma.equals("C")){
                if(hieu < 200){
                    tienDien.trong = hieu * 450;
                }
                else  if(hieu > 200){
                    tienDien.trong = 200 * 450;
                    tienDien.vuot = (hieu - 200) * 1000;
                }
                else tienDien.vuot = 0;
                tienDien.VAT = (int) (tienDien.vuot * 0.05);
            }
            tienDien.tong = tienDien.trong + tienDien.vuot + tienDien.VAT;
        }
        tienDiens.sort(new Comparator<TienDien>() {
            @Override
            public int compare(TienDien o1, TienDien o2) {
                return Integer.compare(o2.tong,o1.tong);
            }
        });
        for(TienDien tienDien : tienDiens){
            System.out.println(tienDien);
        }
    }
}
