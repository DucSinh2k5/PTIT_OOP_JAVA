package model2;

import java.util.Scanner;

public class J08026 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int tc = sc.nextInt();
        while(tc-- > 0){
            int s = sc.nextInt();
            int t = sc.nextInt();
            if(s>=t){
                System.out.println(s-t);
            }
            else{
                int cur = t;
                int c=0;
                while(cur > s){
                    if(cur % 2==0){
                        cur/=2;
                    }
                    else cur+=1;
                    c++;
                }
                c+= s- cur;
                System.out.println(c);
            }
        }
    }

}
