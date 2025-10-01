package model2;

import java.io.File;
import java.util.*;

//class VietTat{
//    public String name, tat;
//    public String ten,ho;
//
//    public VietTat(String name) {
//        this.name = name;
//    }
//    public String toString(){
//        return name;
//    }
//}
//
//
//public class J07071 {
//    public static void main(String[] args) throws Exception {
//        Scanner sc = new Scanner(new File("DANHSACH.in"));
//        int n = Integer.parseInt(sc.nextLine());
//        List<VietTat> vietTats = new ArrayList<>();
//        for(int i=0;i<n;i++){
//            String s = sc.nextLine();
//            vietTats.add(new VietTat(s));
//        }
//
//        for(VietTat vietTat : vietTats){
//            String[] parts = vietTat.name.split(" ");
//            vietTat.ten = parts[parts.length-1];
//            vietTat.ho = parts[0];
//            StringBuilder sb = new StringBuilder();
//            for(String x : parts){
//                sb.append(Character.toUpperCase(x.charAt(0)));
//                if(x!=parts[parts.length-1]){
//                    sb.append(".");
//                }
//            }
//            vietTat.tat = sb.toString();
//        }
//
//        int q = Integer.parseInt(sc.nextLine());
//        while(q-- > 0) {
//            String query = sc.nextLine().trim();
//            String regex = query.replace("*", ".*");
//
//            List<VietTat> ans = new ArrayList<>();
//            for (VietTat vt : vietTats) {
//                if (vt.tat.matches(regex)) {
//                    ans.add(vt);
//                }
//            }
//
//
//            ans.sort(new Comparator<VietTat>() {
//                @Override
//                public int compare(VietTat o1, VietTat o2) {
//                    if(!o1.ten.equals(o2.ten)){
//                        return o1.ten.compareTo(o2.ten);
//                    }
//                    return o1.ho.compareTo(o2.ho);
//                }
//            });
//
//            for(VietTat vietTat:ans){
//                System.out.println(vietTat);
//            }
//        }
//    }
//}


class VietTat {
    public String name, tat;

    public VietTat(String name) {
        this.name = name;
        this.tat = buildTat(name);
    }

    private String buildTat(String s){
        String[] parts = s.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<parts.length;i++){
            sb.append(Character.toUpperCase(parts[i].charAt(0)));
            if(i != parts.length-1) sb.append(".");
        }
        return sb.toString();
    }
}

public class J07071 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("DANHSACH.in"));
        int n = Integer.parseInt(sc.nextLine());
        List<VietTat> vietTats = new ArrayList<>();

        for(int i=0;i<n;i++){
            vietTats.add(new VietTat(sc.nextLine().trim()));
        }

        int q = Integer.parseInt(sc.nextLine());
        while(q-- > 0){
            String query = sc.nextLine().trim();

            List<VietTat> ans = new ArrayList<>();
            for(VietTat vt : vietTats){
                if(match(vt.tat, query)){
                    ans.add(vt);
                }
            }

            ans.sort((a,b)->{
                String[] pa = a.name.split("\\s+");
                String[] pb = b.name.split("\\s+");

                int cmp = pa[pa.length-1].compareTo(pb[pb.length-1]);
                if(cmp != 0) return cmp;

                return pa[0].compareTo(pb[0]);
            });

            for(VietTat vt : ans){
                System.out.println(vt.name);
            }
        }
    }


    static boolean match(String tat, String query){
        String[] a = tat.split("\\.");
        String[] b = query.split("\\.");
        if(a.length != b.length) return false;

        for(int i=0;i<a.length;i++){
            if(!b[i].equals("*") && !a[i].equals(b[i]))
                return false;
        }
        return true;

    }
}
