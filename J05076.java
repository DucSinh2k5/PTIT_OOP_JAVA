package model2;

import java.util.*;

class NhapXuatHang{
    public String ma,name,loai;
    public int nhap,xuat;


    public NhapXuatHang(String ma, String name, String loai) {
        this.ma = ma;
        this.name = name;
        this.loai = loai;
    }

    public String toString(){
        return ma + " "+ name + " " + nhap + " " + xuat;
    }
}
public class J05076 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n =Integer.parseInt(sc.nextLine());
        List<NhapXuatHang> nhapXuatHangs =new ArrayList<>();

        for(int i=0;i<n;i++){
            String ma = sc.nextLine();
            String name = sc.nextLine();
            String loai = sc.nextLine();

            nhapXuatHangs.add(new NhapXuatHang(ma,name,loai));
        }
        int q = Integer.parseInt(sc.nextLine());
        List<NhapXuatHang> nhapXuatHangs1 = new ArrayList<>();
        while(q-- > 0){
            String[] parts = sc.nextLine().split(" ");
            String ma1 = parts[0];
            int nhap1 = Integer.parseInt(parts[1]);
            int sl1 = Integer.parseInt(parts[2]);
            int xuat1 = Integer.parseInt(parts[3]);
            NhapXuatHang x = new NhapXuatHang("","","");
            boolean ok = false;
            for(NhapXuatHang nhapXuatHang : nhapXuatHangs){
                if(nhapXuatHang.ma.equals(ma1)){
                    nhapXuatHang.nhap = nhap1 * sl1;
                    if(nhapXuatHang.loai.equals("A")){
                        nhapXuatHang.xuat = (int) (Integer.parseInt(parts[3]) * Integer.parseInt(parts[2]) * 0.08) + Integer.parseInt(parts[3]) * Integer.parseInt(parts[2]);
                    }
                    else if(nhapXuatHang.loai.equals("B")){
                        nhapXuatHang.xuat = (int) (Integer.parseInt(parts[3]) * Integer.parseInt(parts[2]) * 0.05)  + Integer.parseInt(parts[3]) * Integer.parseInt(parts[2]);
                    }
                    else nhapXuatHang.xuat = (int) (Integer.parseInt(parts[3]) * Integer.parseInt(parts[2]) * 0.02) + Integer.parseInt(parts[3]) * Integer.parseInt(parts[2]);
                    ok = true;
                }
               if(ok){
                   x = nhapXuatHang;
                   break;
               }
            }
           System.out.println(x);

        }

    }
}
