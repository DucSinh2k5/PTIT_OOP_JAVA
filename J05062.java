package model2;

import java.util.*;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Scanner;

class HocBong{
    public String name,kq;
    public double gpa;
    public int drl;

    public HocBong(String name, double gpa, int drl) {
        this.name = name;
        this.gpa = gpa;
        this.drl = drl;
    }

    public String toString(){
        return name +": " + kq;
    }
}
public class J05062 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] parts= sc.nextLine().split(" ");
        int n = Integer.parseInt(parts[0]);
        int m = Integer.parseInt(parts[1]);
        List<HocBong> hocBongs = new ArrayList<>();
        Set<String> se = new LinkedHashSet<>();
        for(int i=0;i<n;i++){
            String s = sc.nextLine();
            String k = sc.nextLine();
            String[] parts2 = k.split(" ");
            double gpa = Double.parseDouble(parts2[0]);
            int drl = Integer.parseInt(parts2[1]);

            hocBongs.add(new HocBong(s,gpa,drl));
            se.add(s);
        }

        hocBongs.sort(new Comparator<HocBong>() {
            @Override
            public int compare(HocBong o1, HocBong o2) {
               if(o1.gpa != o2.gpa){
                   return Double.compare(o2.gpa,o1.gpa);
               }
               return Integer.compare(o2.drl,o1.drl);
            }
        });

//
//        for(int i=0;i<n-1;i++){
//            HocBong x = hocBongs.get(i);
//            if(x.gpa >= 3.60 && x.drl>=90){
//                if(m>0){
//                    x.kq="XUATSAC";
//                    m--;
//                }
//                else if(hocBongs.get(i+1).gpa == x.gpa &&  hocBongs.get(i+1).drl==x.drl){
//                    x.kq = "XUATSAC";
//                }
//                else x.kq ="KHONG";
//            }
//            else if(x.gpa >= 3.20 && x.drl>=80){
//                if(m>0){
//                    x.kq="GIOI";
//                    m--;
//                }
//                else if(hocBongs.get(i+1).gpa == x.gpa &&  hocBongs.get(i+1).drl==x.drl){
//                    x.kq = "GIOI";
//                }
//                else x.kq ="KHONG";
//            }
//            else if(x.gpa >= 2.50 && x.drl>=70){
//                if(m>0){
//                    x.kq="KHA";
//                    m--;
//                }
//                else if(hocBongs.get(i+1).gpa == x.gpa &&  hocBongs.get(i+1).drl==x.drl){
//                    x.kq = "KHA";
//                }
//                else x.kq ="KHONG";
//            }
//            else x.kq="KHONG";
//        }
        int i = 0;
        while(i < n){
            HocBong first = hocBongs.get(i);
            List<HocBong> group = new ArrayList<>();
            group.add(first);

            int j = i+1;
            while(j < n && hocBongs.get(j).gpa == first.gpa && hocBongs.get(j).drl == first.drl){
                group.add(hocBongs.get(j));
                j++;
            }

            // xét cả nhóm
            String loai = "KHONG";
            if(first.gpa >= 3.60 && first.drl >= 90) loai = "XUATSAC";
            else if(first.gpa >= 3.20 && first.drl >= 80) loai = "GIOI";
            else if(first.gpa >= 2.50 && first.drl >= 70) loai = "KHA";

            if(!loai.equals("KHONG")){
                if(m >= group.size()){
                    for(HocBong hb : group) hb.kq = loai;
                    m -= group.size();
                } else {
                    for(HocBong hb : group) hb.kq = "KHONG";
                }
            } else {
                for(HocBong hb : group) hb.kq = "KHONG";
            }

            i = j; // sang nhóm tiếp theo
        }

        for(String x : se)
        {
            for(HocBong hocBong : hocBongs){
                if(hocBong.name.equals(x)){
                    System.out.println(hocBong);
                    break;
                }
            }
        }
    }
}
