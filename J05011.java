package model2;


import java.util.*;

class TinhGio{
    public String ma,ten,vao,ra;
    public int h,p,hieu1;


    public TinhGio(String ma, String ten, String vao, String ra) {
        this.ma = ma;
        this.ten = ten;
        this.vao = vao;
        this.ra = ra;
    }
    public String toString(){
        return ma + " " + ten + " " + h + " gio " + p + " phut";
    }
}
public class J05011 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<TinhGio> tinhGios = new ArrayList<>();
        for(int i=0;i<n;i++){
            String ma = sc.nextLine();
            String ten = sc.nextLine();
            String vao = sc.nextLine();
            String ra = sc.nextLine();

            TinhGio tinhGio = new TinhGio(ma,ten,vao,ra);
            tinhGios.add(tinhGio);
        }

        for(TinhGio tinhGio : tinhGios){
            String[] parts = tinhGio.vao.split(":");
            int vaoh = Integer.parseInt(parts[0]);
            int vaop = Integer.parseInt(parts[1]);
            int tongvao = vaoh * 60 + vaop;

            String[] parts1 = tinhGio.ra.split(":");
            int rah = Integer.parseInt(parts1[0]);
            int rap = Integer.parseInt(parts1[1]);
            int tongra = rah * 60 + rap;

            int hieu = tongra-tongvao;
            tinhGio.h = hieu / 60;
            tinhGio.p = hieu % 60;
            tinhGio.hieu1 = hieu;
        }
        tinhGios.sort(new Comparator<TinhGio>() {
            @Override
            public int compare(TinhGio o1, TinhGio o2) {
                return Double.compare(o2.hieu1,o1.hieu1);
            }
        });
        for(TinhGio tinhGio : tinhGios){
            System.out.println(tinhGio);
        }
    }
}
