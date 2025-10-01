package model2;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.*;


class MonThi{
    public String ma,name,hthuc;

    public MonThi(String ma, String name, String hthuc) {
        this.ma = ma;
        this.name = name;
        this.hthuc = hthuc;
    }
}

class CaThi1{
    public String ngay,gio,phong;
    public String ma ;
    public int id;

    public CaThi1(int id, String ngay, String gio, String phong) {
        this.ngay = ngay;
        this.gio = gio;
        this.phong = phong;
        this.ma= getID(id);
    }
    public String getID(int id){
        return "C" + String.format("%03d",id);
    }

}
class LichThi{
    public  String mca,mamon,nhom,sl;
    public String ngay,gio,phong,ten;

    public LichThi(String mca, String mamon, String nhom, String sl) {
        this.mca = mca;
        this.mamon = mamon;
        this.nhom = nhom;
        this.sl = sl;
    }
    public String toString(){
        return ngay +  " " + phong + " " + ten + " " + nhom + " " + sl;
    }
}
public class J07060 {
    public static void main(String[] args) throws  Exception{
        Scanner sc = new Scanner(new File("MONTHI.in"));
        Scanner sc1 = new Scanner(new File("CATHI.in"));
        Scanner sc2 = new Scanner(new File("LICHTHI.in"));
        int n = Integer.parseInt(sc.nextLine());
        List<MonThi> monThis = new ArrayList<>();
        while(n-->0){
            monThis.add(new MonThi(sc.nextLine(),sc.nextLine(),sc.nextLine()));
        }
        int m = Integer.parseInt(sc1.nextLine());
        List<CaThi1> caThi1s = new ArrayList<>();
        for(int i=0;i<m;i++){
            caThi1s.add(new CaThi1(i+1,sc1.nextLine(),sc1.nextLine(),sc1.nextLine()));
        }
        int k = Integer.parseInt(sc2.nextLine());
        List<LichThi> lichThis = new ArrayList<>();
        while (k-- > 0){
            String[] parts = sc2.nextLine().split(" ");
            lichThis.add(new LichThi(parts[0],parts[1],parts[2],parts[3]));
        }
        //System.out.println(caThi1s.get(0).ma);
        for(LichThi lichThi : lichThis){

            for(CaThi1 caThi1 : caThi1s){
                if(lichThi.mca.equals(caThi1.ma)){
                    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
                    String tmp = caThi1.ngay + " "+ caThi1.gio;
                    Date d1 = sdf.parse(tmp);
                    lichThi.ngay = sdf.format(d1);
                    lichThi.phong = caThi1.phong;
                }
            }
            for(MonThi monThi : monThis){
                if(lichThi.mamon.equals(monThi.ma)){
                    lichThi.ten = monThi.name;
                }
            }
        }

        lichThis.sort(new Comparator<LichThi>() {
            @Override
            public int compare(LichThi o1, LichThi o2) {
                if(!o1.ngay.equals(o2.ngay)){
                    return o1.ngay.compareTo(o2.ngay);
                }
                return o1.mca.compareTo(o2.mca);
            }
        });

        for(LichThi lichThi : lichThis){
            System.out.println(lichThi);
        }
    }
}
