package model2;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.*;


class OnLine{
    public String name, vao, ra;
    public int phut;
    public OnLine(String name, String vao, String ra) {
        this.name = name;
        this.vao = vao;
        this.ra = ra;
    }

    public String toString(){
        return name + " " + phut;
    }
}
public class J07084 {
    public static void main(String[] args)throws  Exception {
        Scanner sc = new Scanner(new File("ONLINE.in"));
        int n = Integer.parseInt(sc.nextLine());
        List<OnLine> onLines = new ArrayList<>();
        while(n-- > 0){
            onLines.add(new OnLine(sc.nextLine(),sc.nextLine(),sc.nextLine()));
        }
        for(OnLine onLine : onLines){
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
            Date d1 = sdf.parse(onLine.vao);
            Date d2 = sdf.parse(onLine.ra);

            long diffMs = d2.getTime() - d1.getTime();
            long diffMinutes = diffMs / (60 * 1000);

            onLine.phut = (int) diffMinutes;
        }
        onLines.sort(new Comparator<OnLine>() {
            @Override
            public int compare(OnLine o1, OnLine o2) {
                if(o1.phut != o2.phut)
                {
                    return Integer.compare(o2.phut, o1.phut);
                }
                return o1.name.compareTo(o2.name);
            }
        });
        for(OnLine onLine : onLines){
            System.out.println(onLine);
        }
    }
}
