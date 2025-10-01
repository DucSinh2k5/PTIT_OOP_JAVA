package model2;


import java.util.*;

class TuyenGiaoVien{
    public String ma,name,kq,mon;
    public int id;
    public double d1,d2,tong,ut;

    public TuyenGiaoVien(String ma, String name, int id, double d1, double d2) {
        this.ma = ma;
        this.name = name;
        this.id = id;
        this.d1 = d1;
        this.d2 = d2;
    }

    public String toString(){
        return "GV" + String.format("%02d", id) + " " + name + " "+ mon +" "+ tong + " " + kq;
    }
}
public class J05014 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<TuyenGiaoVien> tuyenGiaoViens = new ArrayList<>();
        for(int i=0;i<n;i++){
            int id = i+1;
            String name =sc.nextLine();
            String ma = sc.nextLine();
            double d1 = Double.parseDouble(sc.nextLine());
            double d2 = Double.parseDouble(sc.nextLine());
            tuyenGiaoViens.add(new TuyenGiaoVien(ma,name,id,d1,d2));
        }

        for (TuyenGiaoVien tuyenGiaoVien : tuyenGiaoViens){
            if(tuyenGiaoVien.ma.charAt(0)=='A'){
                tuyenGiaoVien.mon = "TOAN";
                if(tuyenGiaoVien.ma.charAt(1) =='1'){
                    tuyenGiaoVien.ut = 2.0;
                }
                else if(tuyenGiaoVien.ma.charAt(1) =='2'){
                    tuyenGiaoVien.ut = 1.5;
                }
                else if(tuyenGiaoVien.ma.charAt(1) =='3'){
                    tuyenGiaoVien.ut = 1.0;
                }
               else if(tuyenGiaoVien.ma.charAt(1) =='4'){
                    tuyenGiaoVien.ut = 0.0;
                }
            }
            if(tuyenGiaoVien.ma.charAt(0)=='B'){
                tuyenGiaoVien.mon = "LY";
                if(tuyenGiaoVien.ma.charAt(1) =='1'){
                    tuyenGiaoVien.ut = 2.0;
                }
                else if(tuyenGiaoVien.ma.charAt(1) =='2'){
                    tuyenGiaoVien.ut = 1.5;
                }
                else if(tuyenGiaoVien.ma.charAt(1) =='3'){
                    tuyenGiaoVien.ut = 1.0;
                }
                else if(tuyenGiaoVien.ma.charAt(1) =='4'){
                    tuyenGiaoVien.ut = 0.0;
                }
            }
            if(tuyenGiaoVien.ma.charAt(0)=='C'){
                tuyenGiaoVien.mon = "HOA";
                if(tuyenGiaoVien.ma.charAt(1) =='1'){
                    tuyenGiaoVien.ut = 2.0;
                }
                else if(tuyenGiaoVien.ma.charAt(1) =='2'){
                    tuyenGiaoVien.ut = 1.5;
                }
                else if(tuyenGiaoVien.ma.charAt(1) =='3'){
                    tuyenGiaoVien.ut = 1.0;
                }
                else if(tuyenGiaoVien.ma.charAt(1) =='4'){
                    tuyenGiaoVien.ut = 0.0;
                }
            }
            tuyenGiaoVien.tong = tuyenGiaoVien.d1 * 2 + tuyenGiaoVien.d2 + tuyenGiaoVien.ut;
            if(tuyenGiaoVien.tong>=18){
                tuyenGiaoVien.kq  = "TRUNG TUYEN";
            }
            else tuyenGiaoVien.kq = "LOAI";
        }
        tuyenGiaoViens.sort(new Comparator<TuyenGiaoVien>() {
            @Override
            public int compare(TuyenGiaoVien o1, TuyenGiaoVien o2) {
                return Double.compare(o2.tong,o1.tong);
            }
        });
        for (TuyenGiaoVien tuyenGiaoVien : tuyenGiaoViens){
            System.out.println(tuyenGiaoVien);
        }


    }
}
