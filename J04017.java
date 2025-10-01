package model2;


import java.util.Scanner;

class Matrix{
    public int n,m;
    public int[][] a;

    public Matrix(int n, int m) {
        this.n = n;
        this.m = m;
        a = new int [n][m];
    }

    public void nextMatrix(Scanner sc){
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                a[i][j] = sc.nextInt();
            }
        }
    }
    public Matrix trans(){
        Matrix b = new Matrix(m,n);

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                b.a[j][i] = a[i][j];
            }
        }
        return b;
    }
    public Matrix mul(Matrix b){
        Matrix c = new Matrix(n,n);
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                c.a[i][j]  =0;
                for(int k=0;k<m;k++){
                    c.a[i][j] += a[i][k] * b.a[k][j];
                }
            }
        }
        return c;
    }

    public String toString(){
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                sb.append(a[i][j]).append(" ");
            }
            sb.append("\n");
        }
        return sb.toString().trim();
    }
}
public class J04017 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt(), m = sc.nextInt();
            Matrix a = new Matrix(n,m);
            a.nextMatrix(sc);
            Matrix b = a.trans();
            System.out.println(a.mul(b));
        }
    }
}
