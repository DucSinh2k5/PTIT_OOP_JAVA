package model2;
import java.util.*;
import java.io.*;
public class J07021 {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(new File("DATA.in"));

        while (sc.hasNextLine()){
            String s =sc.nextLine();
            if(s.equals("END")) break;
            else{
                String[] parts = s.trim().toLowerCase().split("\\s+");
                StringBuilder sb = new StringBuilder();

                for(String w : parts){
                    sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1)).append(" ");
                }
                String kq = sb.toString();
                System.out.println(kq);
            }
        }
    }
}
