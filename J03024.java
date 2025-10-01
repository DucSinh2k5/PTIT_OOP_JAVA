package model2;

import java.util.Scanner;

public class J03024 {

    public static boolean check1(String s){
        int n =s.length();

        for(int i=0;i<n;i++){
            if(s.charAt(i) >= 'A' && s.charAt(i) <='z'){
                return false;
            }

        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());

        while(t-- >0){
            String s= sc.nextLine();
            if(s.charAt(0)=='0' || !check1(s)){
                System.out.println("INVALID");

            }
            else{
                int cc = 0, cl=0;
                int n =s.length();
                for(int i=0;i<s.length();i++){
                    if((s.charAt(i) - '0') % 2==1){
                        cl++;
                    }
                    else cc++;
                }
                if((int)n % 2 == 1 && cl > cc){
                    System.out.println("YES");
                }
                else if((int)n%2==0 && cc > cl) {
                    System.out.println("YES");
                }
                else System.out.println("NO");
            }

        }
    }
}
