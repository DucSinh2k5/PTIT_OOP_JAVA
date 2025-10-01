package model2;

import java.util.*;


class SanPham1{
    public String ma,name, vt;
    public int id, ngay, gia,luong,thu;

    public SanPham1(int id, String name, int ngay, int gia) {
        this.id = id;
        this.name = name;
        this.ngay = ngay;
        this.gia = gia;
    }

    public String toString(){
        return ma + String.format("%02d",id) + " " + name + " " + luong + " " + thu;
    }
}
public class J05047 {
    public static void main(String[] args) {
        Scanner sc =    new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<SanPham1> sanPhamList = new ArrayList<>();
        for(int i=0;i<n;i++){
            int id = 0;
            String name = sc.nextLine();
            int ngay = Integer.parseInt(sc.nextLine());
            int gia = Integer.parseInt(sc.nextLine());

            sanPhamList.add(new SanPham1(id,name,ngay,gia));

        }

        Map<String, Integer> counter = new HashMap<>();

        for(SanPham1 sanPham : sanPhamList){
            StringBuilder sb = new StringBuilder();
            String[] parts = sanPham.name.split(" ");
            for(int i=0;i<2;i++){
                sb.append(parts[i].charAt(0));
            }
            sanPham.ma = sb.toString().toUpperCase();

            if(sanPham.ngay > 10){
                sanPham.luong = (int) ((sanPham.gia * sanPham.ngay) * 0.05);
            }
            else  if(sanPham.ngay >= 8 && sanPham.ngay <= 10){
                sanPham.luong = (int) ((sanPham.gia * sanPham.ngay) * 0.02);
            }
            else  if(sanPham.ngay >= 5 && sanPham.ngay < 8){
                sanPham.luong = (int) ((sanPham.gia * sanPham.ngay) * 0.01);
            }
            else sanPham.luong = (int) ((sanPham.gia * sanPham.ngay) * 0);


            sanPham.thu = sanPham.gia * sanPham.ngay - sanPham.luong;
        }
        for(SanPham1 sanPham : sanPhamList){
            int cnt = counter.getOrDefault(sanPham.ma,0)+1;
            counter.put(sanPham.ma,cnt);
            sanPham.id = cnt;
        }
        sanPhamList.sort(new Comparator<SanPham1>() {
            @Override
            public int compare(SanPham1 o1, SanPham1 o2) {
                return Integer.compare(o2.luong,o1.luong);
            }
        });

        for(SanPham1 sanPham : sanPhamList){
            System.out.println(sanPham);
        }

    }
}
