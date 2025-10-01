package model2;

import java.util.Scanner;

public class J03032 {

    public static String reverse(String s){
        StringBuilder sb = new StringBuilder();

        for(int i = s.length()-1;i>=0;i--){
            sb.append(s.charAt(i));
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = Integer.parseInt(sc.nextLine());

        while (t-- > 0) {
            String s = sc.nextLine().trim();
            String[] words = s.split(" ");

            StringBuilder sb = new StringBuilder();

            for (String w : words) {
                sb.append(reverse(w));
                // sb.reverse();
                sb.append(" ");
            }

//            String[] parts = sb.toString().split("\\s+");
//            for (int i = 0; i < parts.length; i++) {
//                System.out.print(parts[i] + " ");
//
//            }
            System.out.println(sb.toString());


        }
    }
}
