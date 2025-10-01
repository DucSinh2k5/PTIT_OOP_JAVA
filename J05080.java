package model2;

import java.util.*;

class LopHocPhan1{
    public String ma,ten,name;
    public String nhom;

    public LopHocPhan1(String ma, String ten, String name, String nhom) {
        this.ma = ma;
        this.ten = ten;
        this.name = name;
        this.nhom = nhom;
    }
    public String toString(){
        return ma + " " + ten + " " + nhom;
    }
}
public class J05080 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<LopHocPhan1> lopHocPhans = new ArrayList<>();
        Map<String, String> mp = new HashMap<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine();
            String ten = sc.nextLine();
            String nhom = sc.nextLine();
            String name = sc.nextLine();
            lopHocPhans.add(new LopHocPhan1(ma, ten, name, nhom));
            mp.put(name, ten);

        }
        int m = Integer.parseInt(sc.nextLine());
        Vector<String> v = new Vector<>();
        String s = "";
        for (int i = 0; i < m; i++) {
            String gv = sc.nextLine();
            if (mp.containsKey(gv)) {
//                s = mp.get(gv);
                v.add(gv);
            }
        }
        lopHocPhans.sort(new Comparator<LopHocPhan1>() {
            @Override
            public int compare(LopHocPhan1 o1, LopHocPhan1 o2) {
                if (!o1.ma.equals(o2.ma)) {
                    return o1.ma.compareTo(o2.ma);
                }
                return o1.nhom.compareTo(o2.nhom);
            }
        });
//        for(int i=0;i<m;i++){
//            System.out.println(v.get(i));
//        }

        for (int i = 0; i < m; i++) {
            String tengv = v.get(i);
            System.out.println("Danh sach cho giang vien " + tengv + ":");
            for (LopHocPhan1 lhp : lopHocPhans) {
                if (lhp.name.equals(tengv)) {
                    System.out.println(lhp);
                }
            }
        }
    }
}
