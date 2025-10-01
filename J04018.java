package model2;

import java.util.*;

class SoPhuc{
    public int thuc, ao;

    public SoPhuc(int thuc, int ao) {
        this.thuc = thuc;
        this.ao = ao;
    }
    public SoPhuc tong(SoPhuc b){
        SoPhuc kq = new SoPhuc(0,0);
        kq.thuc = b.thuc + this.thuc;
        kq.ao = b.ao + this.ao;
        return kq;
    }
    public String toString(){
        if(ao < 0){
            ao = -1 * ao;
            return thuc + " - " + ao +"i";
        }
        else   return thuc + " + " + ao +"i";
    }
    public SoPhuc nhan(SoPhuc b){
        SoPhuc kq = new SoPhuc(0,0);
        SoPhuc a1 = new SoPhuc(thuc,ao);
        int x1 = thuc * b.thuc - ao * b.ao;
        int y1 = thuc * b.ao + ao * b.thuc;

        kq.thuc = x1;
        kq.ao =y1;
        return kq;
    }


}

public class J04018 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        while(n-- > 0){
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();
            int d = sc.nextInt();
            SoPhuc s1 = new SoPhuc(a,b);
            SoPhuc s2 = new SoPhuc(c,d);
            SoPhuc C = s1.nhan(s1.tong(s2));
            SoPhuc D = (s1.tong(s2)).nhan(s1.tong(s2));
            System.out.print(C);
            System.out.print(", ");
            System.out.println(D);
        }
    }
}
