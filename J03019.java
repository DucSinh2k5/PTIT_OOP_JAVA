package model2;

import java.math.BigInteger;
import java.util.Scanner;

public class J03019 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int n =s.length();
        int c=0;
        int maxx = -1;
     //   System.out.println(s.substring(11));
        while(s.length()>0){
            int cso=0;
            c=0;
            maxx=-1;
            n=s.length();
            for(int i=0;i<n;i++){
                maxx = Math.max(s.charAt(i) - 'a',maxx);
                if(s.charAt(i) - 'a' == maxx){
                    cso = i;
                }
            }
            for(int i=0;i<n;i++){
                if(s.charAt(i) - 'a' == maxx ) c++;
            }
            for(int i=0;i<c;i++)
                System.out.print((char) ('a' + maxx));

            s = s.substring(cso+1);


        }


    }
}
