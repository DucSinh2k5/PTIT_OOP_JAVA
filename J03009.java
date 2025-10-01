package model2;

import java.util.*;
public class J03009 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        for(int i=0;i<t;i++){
            String a = sc.nextLine();
            String[] s1 = a.split(" ");
            String b = sc.nextLine();
            String[] s2 = b.split(" ");

            Set<String> set1 = new HashSet<>();
            Set<String> set2 = new HashSet<>();

            set1.addAll(Arrays.asList(s1));
            set2.addAll(Arrays.asList(s2));
            set1.removeAll(set2);


                for(String s : set1){
                   System.out.print(s+ " ");
                  //  els
                }
            System.out.println();

            }
        }
    }

