/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model2;
import java.util.*;
/**
 *
 * @author Dell
 */
public class J02037 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int tc = 0; tc < t; tc++) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) line = sc.nextLine().trim();

            List<Integer> a = new ArrayList<>();
            String[] parts = line.split("\\s+");
            for (String s : parts) {
                a.add(Integer.parseInt(s));
            }

            int dem2 = 0, dem1 = 0;
            for (int n : a) {
                if (n % 2 == 0) dem2++;
                else dem1++;
            }

            boolean ok = false;
            int tong = a.size();
            if (tong % 2 == 0 && dem2 > dem1) ok = true;
            if (tong % 2 == 1 && dem1 > dem2) ok = true;

            System.out.println(ok ? "YES" : "NO");
        }

    }
}
