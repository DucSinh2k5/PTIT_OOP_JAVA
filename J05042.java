package model2;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;


class XepHang{
    public String name;
    public int ac,nop;

    public XepHang(String name, int ac, int nop) {
        this.name = name;
        this.ac = ac;
        this.nop = nop;
    }

    public String toString(){
        return name + " " + ac + " " + nop;
    }
}
public class J05042 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<XepHang> xepHangList = new ArrayList<>();

        int n = Integer.parseInt(sc.nextLine());
        for(int i=0;i<n;i++){
            String name =sc.nextLine();
            String s = sc.nextLine();
            String[] parts = s.split(" ");
            int ac = Integer.parseInt(parts[0]);
            int nop = Integer.parseInt(parts[1]);

            xepHangList.add(new XepHang(name,ac,nop));
        }
        xepHangList.sort(new Comparator<XepHang>() {
            @Override
            public int compare(XepHang o1, XepHang o2) {
            if(o1.ac != o2.ac){
                return Integer.compare(o2.ac,o1.ac);
            }
            if(o1.nop != o2.nop){
                return Integer.compare(o1.nop,o2.nop);
            }
            return o1.name.compareTo(o2.name);
            }
        });
        for(XepHang xepHang : xepHangList){
            System.out.println(xepHang);
        }
    }
}
