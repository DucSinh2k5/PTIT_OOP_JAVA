package model2;

import java.util.ArrayList;
import java.util.*;

//class ThucTap{
//    public int id;
//    public String ma,name,lop,email,dn;
//
//    public ThucTap(int id, String ma, String name, String lop, String email, String dn) {
//        this.id = id;
//        this.ma = ma;
//        this.name = name;
//        this.lop = lop;
//        this.email = email;
//        this.dn = dn;
//    }
//
//    public String toString(){
//        return id + " " + ma + " " + name+  " " + lop + " " + email + " " + dn;
//    }
//}
public class J05035 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<ThucTap> thucTapList = new ArrayList<>();
        for(int i=0;i<n;i++){
            int id = i + 1;
            String ma = sc.nextLine();
            String name =sc.nextLine();
            String lop =sc.nextLine();
            String email =sc.nextLine();
            String dn =sc.nextLine();

            thucTapList.add(new ThucTap(id,ma,name,lop,email,dn));
        }

        thucTapList.sort(new Comparator<ThucTap>() {
            @Override
            public int compare(ThucTap o1, ThucTap o2) {
                return o1.ma.compareTo(o2.ma);
            }
        });
        int q = Integer.parseInt(sc.nextLine());
        while (q-->0){
            String s= sc.nextLine();
            for(ThucTap thucTap : thucTapList){
                if(thucTap.dn.equals(s)){
                    System.out.println(thucTap);
                }
            }
        }
    }
}
