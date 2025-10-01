package model2;


import java.util.*;
public class J03008 {

    static boolean check(String s) {
        int n = s.length();

        for (int i = 0; i < n; i++) {
            if(s.charAt(i) !='2' && s.charAt(i) !='3' && s.charAt(i) !='5' && s.charAt(i) !='7' ){
                return false;
            }
        }
         return true;

    }
    static boolean check2(String s){
        StringBuilder k = new StringBuilder();
        for(int i=s.length()-1;i>=0;i--){
            k.append(s.charAt(i));
        }
        return  k.toString().equals(s);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());

        for(int i=0;i<t;i++){
            String s=  sc.nextLine();
            if(check(s) && check2(s)){
                System.out.println("YES");
            }
            else System.out.println("NO");
        }
    }
}
