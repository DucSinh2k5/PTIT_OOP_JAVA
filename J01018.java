package model2;

import java.util.*;

public class J01018 {

    static int tong(String s) {
        int sum = 0;
        for (char c : s.toCharArray()) {
            sum += c - '0';
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());

        for(int i=0;i<t;i++){

            String s = sc.nextLine();
            int n= s.length();
            boolean ok= true;

         //   long  kq =(long)(s.charAt(0) - '0');;


            for(int j=1;j<n;j++){
                if(Math.abs((s.charAt(j)-'0') - (s.charAt(j-1) -'0')) != 2){
                    ok = false;
                    break;
                }
               // kq = kq*10+(s.charAt(j)-'0');
            }
            if(ok && tong(s)%10==0){
                System.out.println("YES");
            }
            else System.out.println("NO");


        }
    }
}
