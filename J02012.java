package model2;

import java.util.Scanner;

public class J02012 {

    public static void swap(int[] arr, int i, int j) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];
        for(int i=0;i<n;i++){
            a[i] = sc.nextInt();
        }

        for(int i=0;i<n;i++){
            int j =i;
            while (j>0 && a[j]<a[j-1]){
              swap(a,j,j-1);
              j--;
            }

            System.out.print("Buoc " + (i) + ": ");
            for(int z = 0; z <= i; z++){
                System.out.print(a[z] + " ");
            }
            System.out.println();
        }
    }
}
