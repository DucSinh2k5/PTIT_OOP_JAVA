//package model2;
//
//import java.util.*;
//
//public class J03029 {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        StringBuilder input = new StringBuilder();
//
//
//        while (sc.hasNextLine()) {
//            String line = sc.nextLine().trim();
//            if (!line.isEmpty()) {
//                input.append(line).append(" ");
//            }
//            if(line.endsWith("!")){
//                input.append("!");
//            }
//            else if(line.endsWith("?")){
//                input.append("?");
//            }
//            else input.append(".");
//
//        }
//
//        String s = input.toString().toLowerCase().trim();
//
//        String[] rawSentences = s.split("[.!?]+");
//
//        for (String raw : rawSentences) {
//            String sentence = raw.trim();
//            if (sentence.isEmpty()) continue;
//
//            String[] words = sentence.split("\\s+");
//            StringBuilder sb = new StringBuilder();
//
//
//            sb.append(Character.toUpperCase(words[0].charAt(0)));
//            if (words[0].length() > 1) {
//                sb.append(words[0].substring(1));
//            }
//            sb.append(" ");
//
//            for (int i = 1; i < words.length; i++) {
//                sb.append(words[i]).append(" ");
//            }
//            String result = sb.toString().trim() ;
//            System.out.println(result);
//        }
//    }
//}


package model2;

import java.util.*;

public class J03029 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> sentences = new ArrayList<>();

        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;

            char last = line.charAt(line.length() - 1);
            char endMark;

            if (last == '.' || last == '!' || last == '?') {
                endMark = last;
                line = line.substring(0, line.length() - 1);
            } else {
                endMark = '.';
            }

            sentences.add(line + " " + endMark);
        }

        for (String sen : sentences) {
            sen = sen.toLowerCase().trim();


            String[] words = sen.substring(0, sen.length() - 1).trim().split("\\s+");
            char endMark = sen.charAt(sen.length() - 1);

            StringBuilder sb = new StringBuilder();
            sb.append(Character.toUpperCase(words[0].charAt(0)));
            if (words[0].length() > 1) {
                sb.append(words[0].substring(1));
            }
            sb.append(" ");

            for (int i = 1; i < words.length; i++) {
                sb.append(words[i]).append(" ");
            }


            String result = sb.toString().trim() + endMark;
            System.out.println(result);
        }
    }
}
