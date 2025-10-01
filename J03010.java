package model2;

import java.util.*;

public class J03010 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        Map<String,Integer> emailCount = new HashMap<>();
        for(int i=0;i<t;i++) {
            String s = sc.nextLine().trim();
            String[] words = s.trim().toLowerCase().split("\\s+");
            String ten = words[words.length - 1];
            ten = ten.toLowerCase();


            StringBuilder k = new StringBuilder();

            for (int j = 0; j < words.length - 1; j++) {
                k.append(words[j].charAt(0));
            }

            String emailBase = ten + k.toString();

            int count = emailCount.getOrDefault(emailBase, 0) + 1;
            emailCount.put(emailBase, count);

            if (count == 1) {
                System.out.println(emailBase + "@ptit.edu.vn");
            } else {
                System.out.println(emailBase + count + "@ptit.edu.vn");
            }

        }

    }
}
