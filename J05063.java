//package model2;
//
//import java.util.*;
//
//class DaThuc{
//    public int dau,cuoi;
//    public String s;
//
//    public DaThuc(String s){
//        this.s = s;
//    }
//    public DaThuc cong(DaThuc oth){
//        DaThuc goc = new DaThuc(s);
//        StringBuilder sb = new StringBuilder();
//        String a = goc.s;
//        String b = oth.s;
//        String[] parts1 = a.split("\\+");
//        String[] parts2 = b.split("\\+");
//        for(int i=0;i<parts1.length;i++){
//            String tmp = parts1[i];
//            int dau=0,cuoi=0;
//            for(int j=0;j<tmp.length();j++){
//                if(tmp.charAt(j)=='*'){
//                    dau = Integer.parseInt(tmp.substring(0,j));
//                }
//                if(tmp.charAt(j)=='^'){
//                    cuoi = Integer.parseInt(tmp.substring(j+1));
//                }
//                for(int k=0;k<parts2.length;k++){
//                    String tmp1 = parts2[i];
//                    int dau2=0,cuoi2=0;
//                    for(int z =0;z<tmp1.length();z++){
//                        if(tmp1.charAt(z)=='*'){
//                            dau2 = Integer.parseInt(tmp1.substring(0,z));
//
//                        }
//                        if(tmp1.charAt(z)=='^'){
//                            cuoi2 = Integer.parseInt(tmp1.substring(z+1));
//                        }
//                        if(cuoi == cuoi2){
//                            dau+=dau2;
//                            this.dau = dau;
//                            this.cuoi = cuoi;
//                            String x = dau +"*" + "x" + "^" + cuoi;
//                            sb.append(x).append(" + ");
//                        }
//                    }
//                }
//
//            }
//        }
//        DaThuc kq = new DaThuc(sb.toString());
//        return kq;
//    }
//    public String toString(){
//        return s;
//    }
//}
//public class J05063 {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int t = Integer.parseInt(sc.nextLine());
//        while(t-->0){
//            DaThuc p = new DaThuc(sc.nextLine());
//            DaThuc q = new DaThuc(sc.nextLine());
//            DaThuc r = p.cong(q);
//            System.out.println(r);
//        }
//    }
//}


package model2;

import java.util.*;

class DaThuc {
    Map<Integer, Integer> map = new TreeMap<>(Collections.reverseOrder());

    public DaThuc(String s) {
        String[] parts = s.split("\\+");
        for (String p : parts) {
            p = p.trim();
            if (p.isEmpty()) continue;

            int heSo = 0, soMu = 0;
            int star = p.indexOf('*');
            int hat = p.indexOf('^');

            heSo = Integer.parseInt(p.substring(0, star).trim());
            soMu = Integer.parseInt(p.substring(hat + 1).trim());

            map.put(soMu, map.getOrDefault(soMu, 0) + heSo);
        }
    }

    public DaThuc cong(DaThuc oth) {
        DaThuc res = new DaThuc("0*x^0");
        res.map.clear();

        for (int mu : this.map.keySet()) {
            res.map.put(mu, res.map.getOrDefault(mu, 0) + this.map.get(mu));
        }
        for (int mu : oth.map.keySet()) {
            res.map.put(mu, res.map.getOrDefault(mu, 0) + oth.map.get(mu));
        }
        return res;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<Integer,Integer> e : map.entrySet()) {
            if (e.getValue() == 0) continue;
            if (sb.length() > 0) sb.append(" + ");
            sb.append(e.getValue()).append("*x^").append(e.getKey());
        }
        return sb.toString();
    }
}

public class J05063 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        while (t-- > 0) {
            DaThuc p = new DaThuc(sc.nextLine());
            DaThuc q = new DaThuc(sc.nextLine());
            DaThuc r = p.cong(q);
            System.out.println(r);
        }
    }
}
