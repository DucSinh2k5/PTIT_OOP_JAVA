package model2;

import java.util.Scanner;

public class J03004 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());

        for(int i=0;i<t;i++){
            String  s = sc.nextLine();
            s = s.toLowerCase().trim();
            StringBuilder sb = new StringBuilder();
            String[] words = s.split("\\s+");


            s = sb.toString().trim();
            String ho = words[0];
            String[] words2 = new String[words.length-1];
            ;
            for(int j=1;j< words.length;j++){
                words2[j-1] = words[j];
            }
            for(String w : words2){
                sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1)).append(" ");
            }
            s = sb.toString().trim();
            System.out.print(s+ ", ");
//            for(int j=0;j< words2.length;j++){
//                System.out.print(words2[j] + " ");
//            }
        //    System.out.println();

            ho = ho.toUpperCase();
            System.out.println(ho);
        }
    }
}
