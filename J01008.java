package model2;

import java.util.*;

public class J01008 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        int id = 1;
        while (t-- > 0) {
            long n = sc.nextLong();
            int c=0;
            System.out.print("Test " + id++ + ": ");
            for(int i=2;i<=Math.sqrt(n);i++){
                c=0;
                while(n % i == 0){
                    n /= i;
                    c++;
                }
                if(c>0) System.out.print(i +"(" + c +") ");

            }
            if(n>1){
                System.out.print(n +"(" + 1 + ")\n");
            }
            else System.out.println();
        }
    }
}
