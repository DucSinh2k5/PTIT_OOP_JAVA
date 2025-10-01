//package model2;
//
//import java.util.Scanner;
//
//public class J03022 {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        StringBuilder sb = new StringBuilder();
//        while (sc.hasNext()){
//            String s = sc.next();
//            s= s.toLowerCase();
//            sb.append(s);
//            sb.append(" ");
//        }
//        String[] parts = sb.toString().split(" ");
//        StringBuilder sb2 = new StringBuilder();
//
//        for(int i=0;i<parts.length-1;i++){
//            if(parts[i].contains(".") ||parts[i].contains("?") || parts[i].contains("!")){
//                sb2.append(Character.toUpperCase(parts[i+1].charAt(0))).append(parts[i+1].substring(1)).append(" ");
//            }
//            else sb2.append(parts[i]).append(" ");
//        }
//        String x = sb2.toString();
//        String[] parts2 = x.split(" ");
//        for(String w : parts2){
//            System.out.print(w + " ");
//        }
//    }
//}


package model2;

import java.util.*;

public class J03022 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useDelimiter("\\Z");
        String text = sc.next().toLowerCase().trim();

        StringBuilder result = new StringBuilder();
        boolean capitalizeNext = true;

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if (capitalizeNext && Character.isLetter(c)) {
                result.append(Character.toUpperCase(c));
                capitalizeNext = false;
            } else {
                result.append(c);
            }

            if (c == '.' || c == '?' || c == '!') {
                capitalizeNext = true;
            }
        }
        String[] words = result.toString().trim().split("\\s+");
        for (String w : words) {

            String clean = w.replaceAll("[.?!]", "");

            if (!clean.isEmpty()) {
                System.out.print(clean + " ");
            }

            if (w.contains(".") || w.contains("!") || w.contains("?")) {
                System.out.println();
            }
        }

    }
}
