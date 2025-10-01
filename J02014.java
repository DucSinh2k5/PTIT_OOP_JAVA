package model2;

import java.util.Scanner;

public class J02014 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            int[] b = new int[n];
            int s=0;
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
                s+=a[i];
            }
            b[0] = a[0];
            for (int i = 1; i < n; i++) {
                b[i] = b[i - 1] + a[i];
            }
            int kq =-1;
            int s2=0;
            for(int i=0;i<n;i++){
                if(s-a[i] -s2 == s2){
                    kq=i+1;
                    break;
                }
                s2+=a[i];
            }
            System.out.println(kq);

        }

    }
}
