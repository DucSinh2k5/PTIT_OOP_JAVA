package model2;

import java.util.ArrayList;
import java.util.*;

class ThuPhi{
    public String bien,xe,so,vao,ngay;
    public int tien;
    public ThuPhi(String bien, String xe, String so, String vao, String ngay) {
        this.bien = bien;
        this.xe = xe;
        this.so = so;
        this.vao = vao;
        this.ngay = ngay;
    }
    public String toString(){
        return ngay + ": " + tien;
    }
}

public class PYKT083 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());
        List<ThuPhi> thuPhiList = new ArrayList<>();
        Set<String> set = new TreeSet<>();
        for (int i = 0; i < n; i++)
        {
            String[] parts = sc.nextLine().split(" ");
            thuPhiList.add(new ThuPhi(parts[0],parts[1],parts[2],parts[3],parts[4]));
            set.add(parts[4]);
        }
        for(String s : set){
            int tong =0;
            for(ThuPhi thuPhi : thuPhiList){
                if(thuPhi.ngay.equals(s)){
                    if(thuPhi.so.equals("5") && thuPhi.vao.equals("IN")){
                        tong+=10000;
                    }
                    else if(thuPhi.so.equals("7")&& thuPhi.vao.equals("IN")){
                        tong+=15000;
                    }
                    else if(thuPhi.so.equals("2")&& thuPhi.vao.equals("IN")){
                        tong+=20000;
                    }
                    else if(thuPhi.so.equals("29")&& thuPhi.vao.equals("IN")){
                        tong+=50000;
                    }
                    else  if(thuPhi.so.equals("45")&& thuPhi.vao.equals("IN")){
                        tong+=70000;
                    }
                    thuPhi.tien=tong;

                }
            }
        }
        for(String s : set){
            ThuPhi tmp = new ThuPhi("","","","","");
            for(ThuPhi thuPhi : thuPhiList){
                if(thuPhi.ngay.equals(s)){
                    tmp = thuPhi;
                }
            }
            System.out.println(tmp);
        }

    }
}
