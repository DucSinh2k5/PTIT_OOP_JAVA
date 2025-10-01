package model2;

import java.util.*;


class NhanVien2{
    public String ma,name;
    public String chuc,luong,id;

    public NhanVien2(String ma, String name) {
        this.ma = ma;
        this.name = name;
    }
    public String toString(){
        return name + " " + chuc + " " + id + " " + luong;
    }
}
public class J05065 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<NhanVien2> nhanVien2s = new ArrayList<>();
        Map<String,Integer> mp = new LinkedHashMap<>();
        int c=0,d=0,e=0;
        for(int i=0;i<n;i++){
            String[] parts = sc.nextLine().split(" ");
            StringBuilder sb = new StringBuilder();
            String ma = parts[0];

            String tmp = ma.substring(0,2);
            if(tmp.equals("GD")) c++;
            if(tmp.equals("TP")) d++;
            if(tmp.equals("PP")) e++;
            if(c>1){
                if(tmp.equals("GD")) {
                    String tmp1 = ma.substring(2);
                    StringBuilder sb1 = new StringBuilder();
                    sb1.append("NV").append(tmp1);
                    ma =sb1.toString();
                }
            }
            if(d>3){
                if(tmp.equals("TP")) {
                    String tmp1 = ma.substring(2);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("NV").append(tmp1);
                    ma = sb2.toString();
                }
            }
            if(e>3){
                if(tmp.equals("PP")) {
                    String tmp1 = ma.substring(2);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("NV").append(tmp1);
                    ma = sb2.toString();
                }
            }

            for(int j=1;j<parts.length;j++){
                sb.append(parts[j]);
                if(j!=parts.length-1) sb.append(" ");
            }
            String name = sb.toString().trim();
            nhanVien2s.add(new NhanVien2(ma,name));

        }
        List<String> list1 = new ArrayList<>();
        int q = Integer.parseInt(sc.nextLine());
        while(q-->0){
            String s= sc.nextLine();
            list1.add(s);
        }

        for(NhanVien2 nhanVien2 : nhanVien2s) {
            nhanVien2.chuc = nhanVien2.ma.substring(0, 2);
            nhanVien2.luong = nhanVien2.ma.substring(2, 4);
            nhanVien2.id = nhanVien2.ma.substring(4);
        }
        nhanVien2s.sort(new Comparator<NhanVien2>() {
            @Override
            public int compare(NhanVien2 o1, NhanVien2 o2) {
               if(!o1.luong.equals(o2.luong)){
                   return o2.luong.compareTo(o1.luong);
               }
               return o1.id.compareTo(o2.id);
            }
        });
        for(String x : list1) {
            for (NhanVien2 nhanVien2 : nhanVien2s) {
                    if(nhanVien2.chuc.equals(x)){
                        System.out.println(nhanVien2);
                    }
            }
            System.out.println();
        }
        }
    }

