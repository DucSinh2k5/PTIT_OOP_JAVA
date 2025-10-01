//package model2;
//import java.io.*;
//import java.util.*;
//public class J07001 {
//
//        public static void main(String[] args) throws Exception {
//            Scanner sc = new Scanner(new File("DATA.in"));
//            while (sc.hasNextLine())
//                System.out.println(sc.nextLine());
//            sc.close();
//        }
//
//
//}


import java.io.*;

public class J07001 {
    public static void main(String[] args) {

        File file = new File("DATA.in");

        try (FileInputStream fis = new FileInputStream(file);
             BufferedInputStream bis = new BufferedInputStream(fis)) {

            byte[] buffer = new byte[8192];
            int len;
            while ((len = bis.read(buffer)) != -1) {
                System.out.write(buffer, 0, len);
            }
            System.out.flush();
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + file.getName());
        } catch (IOException e) {
            System.err.println("I/O error: " + e.getMessage());
        }
    }
}
