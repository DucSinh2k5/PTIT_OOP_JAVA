//package model2;
//
//import java.util.*;
//
//class DuaXeDap{
//    public String name,dc,tg,tat;
//    public int time,tocdo;
//
//
//    public DuaXeDap(String name, String dc, String tg) {
//        this.name = name;
//        this.dc = dc;
//        this.tg = tg;
//    }
//    public String toString(){
//        return tat + " " + name + " " + dc + " " + tocdo +" Km/h";
//    }
//}
//public class J05015 {
//    public static void main(String[] args) {
//        Scanner sc =  new Scanner(System.in);
//        int n = Integer.parseInt(sc.nextLine());
//        List<DuaXeDap> duaXeDaps = new ArrayList<>();
//
//        for(int i=0;i<n;i++){
//            String name = sc.nextLine();
//            String dc = sc.nextLine();
//            String tg = sc.nextLine();
//            duaXeDaps.add(new DuaXeDap(name,dc,tg));
//        }
//        int dau = 360;
//        for(DuaXeDap duaXeDap : duaXeDaps){
//            String[] parts = duaXeDap.tg.split(":");
//            int cuoi = Integer.parseInt(parts[0]) * 60 + Integer.parseInt(parts[1]);
//            double hieu = (double) (cuoi - dau) / 60;
//            duaXeDap.tocdo = (int) (Math.round(120 / hieu));
//            StringBuilder sb = new StringBuilder();
//            String[] parts2 = duaXeDap.dc.split(" ");
//            for(int i= 0;i<parts2.length;i++){
//                sb.append(parts2[i].charAt(0));
//            }
//            parts2 = duaXeDap.name.split(" ");
//            for(int i=0;i<parts2.length;i++){
//                sb.append(parts2[i].charAt(0));
//            }
//            duaXeDap.tat = sb.toString();
//
//
//        }
//        duaXeDaps.sort(new Comparator<DuaXeDap>() {
//            @Override
//            public int compare(DuaXeDap o1, DuaXeDap o2) {
//                return Integer.compare(o2.tocdo,o1.tocdo);
//            }
//        });
//
//        for(DuaXeDap duaXeDap : duaXeDaps){
//            System.out.println(duaXeDap);
//        }
//
//    }
//}


package model2;

import java.util.*;

class DuaXeDap {
    public String name, dc, tg, tat;
    public int tocdo;

    public DuaXeDap(String name, String dc, String tg) {
        this.name = name;
        this.dc = dc;
        this.tg = tg;
    }

    @Override
    public String toString() {
        return tat + " " + name + " " + dc + " " + tocdo + " Km/h";
    }
}

public class J05015 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        List<DuaXeDap> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String name = sc.nextLine().trim();
            String dc = sc.nextLine().trim();
            String tg = sc.nextLine().trim();
            list.add(new DuaXeDap(name, dc, tg));
        }

        final int START_MINUTES = 6 * 60;
        final double DISTANCE = 120.0;

        for (DuaXeDap d : list) {

            boolean validTime = true;
            int cuoi = 0;
            String[] tp = d.tg.split(":");
            if (tp.length >= 2) {
                try {
                    int hh = Integer.parseInt(tp[0].trim());
                    int mm = Integer.parseInt(tp[1].trim());
                    cuoi = hh * 60 + mm;
                } catch (NumberFormatException e) {
                    validTime = false;
                }
            } else {
                validTime = false;
            }

            double hieu = validTime ? (double) (cuoi - START_MINUTES) / 60.0 : 0.0;
            if (!validTime || hieu <= 0.0 || Double.isInfinite(hieu) || Double.isNaN(hieu)) {

                d.tocdo = 0;
            } else {
                double speed = DISTANCE / hieu;
                d.tocdo = (int) Math.round(speed);
            }


            StringBuilder sb = new StringBuilder();
            String[] addrParts = d.dc.trim().split("\\s+");
            for (String token : addrParts) {
                if (!token.isEmpty()) sb.append(Character.toUpperCase(token.charAt(0)));
            }
            String[] nameParts = d.name.trim().split("\\s+");
            for (String token : nameParts) {
                if (!token.isEmpty()) sb.append(Character.toUpperCase(token.charAt(0)));
            }
            d.tat = sb.toString();
        }


        list.sort((a, b) -> Integer.compare(b.tocdo, a.tocdo));

        // in kết quả
        for (DuaXeDap d : list) {
            System.out.println(d);
        }
    }
}
