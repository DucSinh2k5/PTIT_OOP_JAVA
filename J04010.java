/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model2;
import java.util.*;
/**
 *
 * @author Dell
 */


public class J04010 {

    public static double kc(double a, double b,double c, double d){
        double x = Math.sqrt((a-c) * (a-c) + (b-d) * (b-d));
        return x;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            double a = sc.nextDouble();
            double b = sc.nextDouble();
            double c = sc.nextDouble();
            double d = sc.nextDouble();
            double e = sc.nextDouble();
            double f = sc.nextDouble();
            double A = kc(a,b,c,d);
            double B = kc(a,b,e,f);
            double C = kc(c,d,e,f);
            boolean ok = true;
            if(A+B<=C || A+C<= B || B+C<=A){
                ok = false;
            }
            if(!ok){
                System.out.println("INVALID");

            }
            else{
                double p = (A+B+C) / 2;
                double S = Math.sqrt(p*(p-A)*(p-B)*(p-C));
                System.out.println(String.format("%.3f",Math.PI * (A*B*C/(4*S)) * (A*B*C/(4*S))));
            }

        }
    }
}
