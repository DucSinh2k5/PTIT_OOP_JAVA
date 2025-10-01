package model2;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;


class ChuanHoa{
    public String name,ho,ten,dem;

    public ChuanHoa(String name) {
        this.name = name;
    }

    public String toString(){
        return name;
    }
}

public class J07072 {
    public static void main(String[] args) throws  Exception{
        Scanner sc = new Scanner(new File("DANHSACH.in"));
        List<ChuanHoa> list  = new ArrayList<>();
        while(sc.hasNext()){
            String s=  sc.nextLine();
            s = s.trim().toLowerCase();
            String[] parts = s.split("\\s+");
            StringBuilder sb = new StringBuilder();
            for(String w:parts){
                sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1)).append(" ");
            }
            list.add(new ChuanHoa(sb.toString().trim()));
        }
        for(ChuanHoa chuanHoa : list){
            String[] parts = chuanHoa.name.split(" ");
            chuanHoa.ho = parts[0];
            chuanHoa.ten = parts[parts.length-1];
            StringBuilder sb = new StringBuilder();
            for(int i=1;i<parts.length-1;i++){
                sb.append(parts[i]);
                if(i!= parts.length-2) sb.append(" ");
            }
            chuanHoa.dem = sb.toString().trim();
        }

        list.sort(new Comparator<ChuanHoa>() {
            @Override
            public int compare(ChuanHoa o1, ChuanHoa o2) {
                if(!o1.ten.equals(o2.ten)){
                    return o1.ten.compareTo(o2.ten);
                }
                if(!o1.ho.equals(o2.ho)){
                    return o1.ho.compareTo(o2.ho);
                }
                return o1.dem.compareTo(o2.dem);
            }
        });
        for(ChuanHoa chuanHoa : list){
            System.out.println(chuanHoa);
        }


    }
}
