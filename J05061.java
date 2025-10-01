package model2;

import java.util.*;

import static java.lang.Math.min;

class XetTuyen1{
    public String name,ns,kq;
    public double d1,d2,tong,thuong;
    public int ma, tuoi;
    public XetTuyen1(int ma, String name, String ns, double d1, double d2) {
        this.ma = ma;
        this.name = name;
        this.ns = ns;
        this.d1 = d1;
        this.d2 = d2;
    }

    public String toString(){
        return "PH" + String.format("%02d", ma) + " " + name + " " + tuoi + " " + String.format("%.0f",tong) + " " + kq;
    }
}

public class J05061 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<XetTuyen1> xetTuyens = new ArrayList<>();

        int n = Integer.parseInt(sc.nextLine());

        for(int i=0;i<n;i++){
            int id = i+1;
            String name = sc.nextLine();
            String ns = sc.nextLine();
            double d1 = Double.parseDouble(sc.nextLine());
            double d2 = Double.parseDouble(sc.nextLine());

            xetTuyens.add(new XetTuyen1(id,name,ns,d1,d2));
        }

        for(XetTuyen1 xetTuyen:xetTuyens){
            xetTuyen.tong =  xetTuyen.d1 + xetTuyen.d2;
            if(min(xetTuyen.d1,xetTuyen.d2) >= 8){
                xetTuyen.thuong = 1;
            }
            else if(min(xetTuyen.d1,xetTuyen.d2) >= 7.5){
                xetTuyen.thuong = 0.5;
            }
            else xetTuyen.thuong=0;
            xetTuyen.tong/=2;
            xetTuyen.tong= (int)Math.round(xetTuyen.tong + xetTuyen.thuong);
            if(xetTuyen.tong > 10) xetTuyen.tong = 10;
            if(xetTuyen.tong < 5){
                xetTuyen.kq = "Truot";
            }
            else  if((int)xetTuyen.tong >=5 && (int)xetTuyen.tong <=6){
                xetTuyen.kq = "Trung binh";
            }
            else if(xetTuyen.tong == 7) xetTuyen.kq = "Kha";
            else if(xetTuyen.tong == 8) xetTuyen.kq = "Gioi";
            else if(xetTuyen.tong == 9 || xetTuyen.tong==10) xetTuyen.kq = "Xuat sac";
            xetTuyen.tuoi = 2021- Integer.parseInt(xetTuyen.ns.substring(6,10));
        }

        xetTuyens.sort(new Comparator<XetTuyen1>() {
            @Override
            public int compare(XetTuyen1 o1, XetTuyen1 o2) {
                if(o1.tong != o2.tong){
                    return Integer.compare((int) o2.tong, (int) o1.tong);
                }
                return Integer.compare(o1.ma,o2.ma);
            }
        });
        for(XetTuyen1 xetTuyen:xetTuyens){
            System.out.println(xetTuyen);
        }
    }
}
