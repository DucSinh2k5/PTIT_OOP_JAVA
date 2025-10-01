package model2;

import java.util.*;


public class Test1 {
     public static double max(double a, double b, double c){
         double maxx=-1.0;
         if(a>b && a>c){
             maxx=a;
         }
         else if(b>a && b>c){
             maxx=b;
         }
         else maxx=c;
         return  maxx;
        //return Math.max(Math.max(a,Math.max(b,Math.max(a,c))));
     }
    public static String dientichTamGiac(double a, double b, double c){
         double p = (a+b+c)/2;
         double dientich = 0.0;
         if(a+b>c && a+c>b && b+c>a){
             dientich = Math.sqrt(p*(p-a) *(p-b) * (p-c));
         }
         else {
             return "khong phai canh tam giac";
         }
         return String.format("%.2f",dientich);

    }

    public static double sinx(double x, double ep){
        return Math.sin(x);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double a, b, c,ep;
        a = in.nextDouble();
        b = in.nextDouble();
        c = in.nextDouble();
        ep = in.nextDouble();
        System.out.println(max(a, b, c));
        System.out.println(dientichTamGiac(a, b, c));
        System.out.println(String.format("%.4f", sinx(a, ep)));
    }
}
