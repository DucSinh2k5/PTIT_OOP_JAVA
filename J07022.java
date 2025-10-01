package model2;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class J07022 {

    public static boolean isInteger(String s) {
        try {
            Integer.parseInt(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static void main(String[] args)throws Exception {
        Scanner sc = new Scanner(new File("DATA.in"));
        List<String> list = new ArrayList<>();

        while (sc.hasNext()){
            String s = sc.next();
            if(!isInteger(s)){
                list.add(s);
            }
        }
        list.sort(new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                return o1.compareTo(o2);
            }
        });
        for(String x : list){
            System.out.print(x+" ");
        }
    }
}
