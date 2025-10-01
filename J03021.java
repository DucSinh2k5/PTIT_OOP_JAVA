package model2;

import java.util.Scanner;

public class J03021 {


    public static char dem(char ch){
        ch = Character.toUpperCase(ch);
        if(ch >= 'A' && ch <='Z'){
            if("ABC".indexOf(ch) >=0 )return '2';
            if("DEF".indexOf(ch) >=0 )return '3';
            if("GHI".indexOf(ch) >=0 )return '4';
            if("JKL".indexOf(ch) >=0 )return '5';
            if("MNO".indexOf(ch) >=0 )return '6';
            if("PQRS".indexOf(ch) >=0 )return '7';
            if("TUV".indexOf(ch) >=0 )return '8';
            if("WXYZ".indexOf(ch) >=0 )return '9';
        }
        return 0;
    }
    public static boolean check(String s){
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        for(int i=n-1;i>=0;i--){
            sb.append(s.charAt(i));
        }
        String k = sb.toString();
        if(k.equals(s)) return true;
        return  false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());

        while(t-- > 0){
            String s = sc.nextLine();
            StringBuilder sb = new StringBuilder();
            for(int i=0;i<s.length();i++){
                char ch = s.charAt(i);
                sb.append(dem(ch));
            }
            String kq = sb.toString();
            if(check(kq)){
                System.out.println("YES");
            }
            else System.out.println("NO");
        }
    }
}
