package model2;

import java.util.*;

class Data{
    int[][] a = new int[2][3];
    int cou;

    void input(Scanner sc) {
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                a[i][j] = sc.nextInt();
            }
        }
    }

    void xoayTrai() {
        int x = a[0][0], y = a[0][1], z = a[1][0], t = a[1][1];
        a[0][0] = z;
        a[0][1] = x;
        a[1][0] = t;
        a[1][1] = y;
    }

    void xoayPhai() {
        int x = a[0][1], y = a[0][2], z = a[1][1], t = a[1][2];
        a[0][1] = z;
        a[0][2] = x;
        a[1][1] = t;
        a[1][2] = y;
    }


    Data cloneData() {
        Data res = new Data();
        for (int i = 0; i < 2; i++) {
            System.arraycopy(this.a[i], 0, res.a[i], 0, 3);
        }
        res.cou = this.cou;
        return res;
    }

    boolean isEqual(Data other) {
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                if (this.a[i][j] != other.a[i][j]) return false;
            }
        }
        return true;
    }
}

public class J08025 {
    public static void TestCase(Scanner sc) {
        Data A = new Data();
        Data B = new Data();
        A.input(sc);
        B.input(sc);

        Queue<Data> q = new LinkedList<>();
        q.add(A);

        while (!q.isEmpty()) {
            Data temp = q.poll();
            if (temp.isEqual(B)) {
                System.out.print(temp.cou);
                return;
            }

            Data x = temp.cloneData();
            Data y = temp.cloneData();

            x.xoayTrai();
            y.xoayPhai();

            x.cou = temp.cou + 1;
            y.cou = temp.cou + 1;

            q.add(x);
            q.add(y);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            TestCase(sc);
            System.out.println();
        }
        sc.close();
    }
}
