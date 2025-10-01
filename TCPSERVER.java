package model2;

import java.io.*;
import java.net.*;

public class TCPSERVER {
    public static void main(String[] args) {
        int port = 5000; // cổng lắng nghe
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server TCP đang lắng nghe tại cổng " + port);

            while (true) {
                Socket socket = serverSocket.accept(); // chấp nhận kết nối từ client
                System.out.println("Kết nối từ " + socket.getInetAddress());

                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

                String message = in.readLine();
                System.out.println("Nhận từ client: " + message);

                out.println("Server đã nhận: " + message); // phản hồi

                socket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
