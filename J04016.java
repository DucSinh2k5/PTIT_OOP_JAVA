package model2;

import java.util.Scanner;

class Matrix1{
    public int n,m,p;
    public int[][] a;

    public Matrix1(int n, int m) {
        this.n = n;
        this.m = m;
        a = new int [n][m];
    }
    public void nextMatrix1(Scanner sc){
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                a[i][j] =sc.nextInt();
            }
        }
    }

    public Matrix1 mul(Matrix1 b){
        Matrix1 c = new Matrix1(n,b.m);
        for(int i=0;i<n;i++){
            for(int j=0;j<b.m;j++){
                c.a[i][j] =0;
                for(int k =0;k<m;k++){
                    c.a[i][j] += a[i][k] * b.a[k][j];
                }
            }
        }
        return c;
    }
    public String toString(){
        StringBuilder sb =new StringBuilder();
        for(int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                sb.append(a[i][j]).append(" ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}

public class J04016 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt(), p = sc.nextInt();
        Matrix1 a = new Matrix1(n,m);
        a.nextMatrix1(sc);
        Matrix1 b = new Matrix1(m,p);
        b.nextMatrix1(sc);
        System.out.println(a.mul(b));
    }
}
