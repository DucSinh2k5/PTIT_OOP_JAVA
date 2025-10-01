package model2;

import java.util.*;

class XepHangHocSinh{
    public String name,tt;
    public double diem;
    public int xh,ma;

    public XepHangHocSinh(int ma,String name, double diem) {
        this.ma = ma;
        this.name = name;
        this.diem = diem;
    }
    public String toString(){
        return "HS" + String.format("%02d", ma) + " " + name + " " + String.format("%.1f",diem) + " " + tt + " " + xh;
    }
}
public class J05054 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<XepHangHocSinh> xepHangHocSinhs = new ArrayList<>();
        Map<Double,Integer> mp = new HashMap<>();
        Vector<Double> v = new Vector<>();

        int n = Integer.parseInt(sc.nextLine());

        for(int i=0;i<n;i++){
            int id = i + 1;
            String name = sc.nextLine();
            double diem = Double.parseDouble(sc.nextLine());
            xepHangHocSinhs.add(new XepHangHocSinh(id,name,diem));

        }


        for(XepHangHocSinh xepHangHocSinh : xepHangHocSinhs){
            if(xepHangHocSinh.diem < 5.0) xepHangHocSinh.tt = "Yeu";
            else if(xepHangHocSinh.diem < 7.0 && xepHangHocSinh.diem >5) xepHangHocSinh.tt = "Trung Binh";
            else if(xepHangHocSinh.diem < 9.0 && xepHangHocSinh.diem >7) xepHangHocSinh.tt = "Kha";
            else xepHangHocSinh.tt = "Gioi";
            v.add(xepHangHocSinh.diem);
        }

        v.sort(Collections.reverseOrder());
        int rank = 1;
        int c=1;
        double prev =Double.NaN;
        for(double val : v){
            c++;
            if(!mp.containsKey(val)){
                mp.put(val,c);
            }
        }



        for(XepHangHocSinh xepHangHocSinh : xepHangHocSinhs){
            if(mp.containsKey(xepHangHocSinh.diem)){
                xepHangHocSinh.xh = mp.get(xepHangHocSinh.diem) - 1;
            }

        }

        for(XepHangHocSinh xepHangHocSinh : xepHangHocSinhs) {
            System.out.println(xepHangHocSinh);
        }
    }
}
