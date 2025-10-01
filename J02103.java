package model2;

import java.util.Scanner;

public class J02103 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
       for(int z =1;z<=t;z++){
            int n =sc.nextInt();
            int m =sc.nextInt();
            int[][] a = new int[n][m];
            int[][] b = new int[m][n];
            int[][] c = new int[n][n];
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    a[i][j]=sc.nextInt();
                }
            }
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    b[j][i] = a[i][j];
                }
            }

            for(int i=0;i<n;i++){
                for(int j=0;j<n;j++){
                    c[i][j]=0;
                    for(int k=0;k<m;k++){
                        c[i][j] += a[i][k] * b[k][j];
                    }
                }
            }
            System.out.println("Test " +(z) +":" );
            for(int i=0;i<n;i++) {
                for (int j = 0; j < n; j++) {
                    System.out.print(c[i][j] + " ");
                }
                 System.out.println();
            }
        }
    }
}
