package model2;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;


//class TapHoa{
//    public String ten, kq;
//    public int ma,gianhap,sl;
//    public int pvc,tt,gb;
//
//    public TapHoa(String ten, String kq, int ma, int gianhap, int sl) {
//        this.ten = ten;
//        this.kq = kq;
//        this.ma = ma;
//        this.gianhap = gianhap;
//        this.sl = sl;
//    }
//
//    public String toString(){
//        return "MH" + String.format("%02d",ma) + " " + ten + " " + kq + " "+ pvc + " " + tt + " " + gb;
//    }
//}
public class J05037{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());

        List<TapHoa> tapHoas = new ArrayList<>();

        for(int i=0;i<n;i++){
            int id = i + 1;
            String ten = sc.nextLine();
            String kq = sc.nextLine();
            int gianhap = Integer.parseInt(sc.nextLine());
            int sl = Integer.parseInt(sc.nextLine());

            tapHoas.add(new TapHoa(ten,kq,id,gianhap,sl));
        }
        for(TapHoa tapHoa : tapHoas){
            tapHoa.pvc = (int) Math.round((tapHoa.gianhap * tapHoa.sl) * 0.05);
            tapHoa.tt = (int) Math.round((tapHoa.gianhap * tapHoa.sl) +tapHoa.pvc);
            tapHoa.gb = (int) (Math.ceil(((tapHoa.tt + tapHoa.tt * 0.02) / tapHoa.sl) / 100.0) * 100);

        }
        tapHoas.sort(new Comparator<TapHoa>() {
            @Override
            public int compare(TapHoa o1, TapHoa o2) {
              return Integer.compare(o2.gb,o1.gb);
            }
        });
        for(TapHoa tapHoa : tapHoas){
            System.out.println(tapHoa);
        }


    }
}
