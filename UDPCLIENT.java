package model2;

import java.net.*;

public class UDPCLIENT {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 6000;

        try (DatagramSocket socket = new DatagramSocket()) {
            String message = "Xin chào Server UDP!";
            byte[] data = message.getBytes();

            InetAddress address = InetAddress.getByName(host);
            DatagramPacket packet = new DatagramPacket(data, data.length, address, port);

            socket.send(packet);

            // Nhận phản hồi
            byte[] buffer = new byte[1024];
            DatagramPacket response = new DatagramPacket(buffer, buffer.length);
            socket.receive(response);

            String reply = new String(response.getData(), 0, response.getLength());
            System.out.println("Phản hồi từ server: " + reply);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
