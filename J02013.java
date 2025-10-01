package model2;

import java.util.Scanner;

public class J02013 {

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

        for(int i=1;i<n;i++){
            boolean is_sorted = true;
            for (int j = 0; j < n - i; ++j) {
                if (a[j] > a[j + 1]) {
                    swap(a,j,j+1);
                    is_sorted = false;
                }
            }
            if (is_sorted) break;
            System.out.print("Buoc " + (i) + ": ");
            for(int z = 0; z < n; z++){
                System.out.print(a[z] + " ");
            }
            System.out.println();
        }
    }
}
