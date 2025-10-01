package model2;

import java.io.File;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class J07078 {
    public static void main(String[] args)throws Exception {
        Scanner sc = new Scanner(new File("STRING.in"));
        int n = Integer.parseInt(sc.nextLine());

        for(int i=0;i<n;i++){
            Set<Character> set = new LinkedHashSet<>();
            String s1 = sc.nextLine();
            String s2 = sc.nextLine();
            for(int j=0;j<s1.length()-s2.length()+1;j++){
                String tmp = s1.substring(j,j+s2.length());
                if(tmp.equals(s2)){
                    System.out.print((j+1) + " ");
                }
            }
            System.out.println();
        }

    }
}
