package model2;

import java.util.*;

class LopHocPhan{
    public String ma,ten,name;
    public String nhom;

    public LopHocPhan(String ma, String ten, String name, String nhom) {
        this.ma = ma;
        this.ten = ten;
        this.name = name;
        this.nhom = nhom;
    }
    public String toString(){
        return nhom + " " + name;
    }
}
public class J05079 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<LopHocPhan> lopHocPhans = new ArrayList<>();
        Map<String,String> mp =new HashMap<>();
        for(int i=0;i<n;i++){
            String ma = sc.nextLine();
            String ten =sc.nextLine();
            String nhom =sc.nextLine();
            String name =sc.nextLine();
            lopHocPhans.add(new LopHocPhan(ma,ten,name,nhom));
            mp.put(ma,ten);

        }
        int m = Integer.parseInt(sc.nextLine());
        Vector<String> v = new Vector<>();
        String s = "";
        for(int i=0;i<m;i++){
            String lop = sc.nextLine();
            if(mp.containsKey(lop)){
                s = mp.get(lop);
                v.add(lop);
            }
        }
        lopHocPhans.sort(new Comparator<LopHocPhan>() {
            @Override
            public int compare(LopHocPhan o1, LopHocPhan o2) {
                return o1.nhom.compareTo(o2.nhom);
            }
        });
        for (int i=0; i<m; i++) {
            String maMon = v.get(i);
            String tenMon = mp.get(maMon);
            System.out.println("Danh sach nhom lop mon " + tenMon + ":");
            for (LopHocPhan lhp : lopHocPhans) {
                if (lhp.ma.equals(maMon)) {
                    System.out.println(lhp);
                }
            }
        }
    }
}
