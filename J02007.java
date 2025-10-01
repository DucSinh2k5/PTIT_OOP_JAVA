package model2;

import java.util.Scanner;

public class J02007 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();
        boolean[] check = new boolean[10000];
        for (int tc = 1; tc <= T; tc++) {
            int n = sc.nextInt();
            int[] a = new int[n];

            for(int i=0;i<n;i++){
                a[i]=sc.nextInt();
                check[a[i]]=false;
            }
            int c=1;
            System.out.print("Test " + (tc) +":\n");

            for(int i=0;i<n;i++){

                for(int j=i+1;j<n;j++){
                    if(a[j] == a[i]){
                        c++;
                    }
                }
                if(check[a[i]]==false) {
                    System.out.print(a[i] + " xuat hien " + c + " lan\n");
                    check[a[i]] = true;
                }
                c=1;
            }

        }
    }
}
