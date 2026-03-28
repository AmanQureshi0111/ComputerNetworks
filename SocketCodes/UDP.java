package SocketCodes;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class UDP {
    public static void main(String[] args) {
        try {
            DatagramSocket serverSocket = new DatagramSocket(8080);
            byte[] receiveBuffer = new byte[1024];
            byte[] sendBuffer;

            System.out.println("Server is listening on port 8080...");

            while (true) {
                // Receive packet from client
                DatagramPacket receivePacket = new DatagramPacket(receiveBuffer, receiveBuffer.length);
                serverSocket.receive(receivePacket);

                String clientMessage = new String(receivePacket.getData(), 0, receivePacket.getLength());
                System.out.println("Received from client: " + clientMessage);

                // Respond to client
                String response = "Acknowledged: " + clientMessage;
                sendBuffer = response.getBytes();

                InetAddress clientAddress = receivePacket.getAddress();
                int clientPort = receivePacket.getPort();
                DatagramPacket sendPacket = new DatagramPacket(sendBuffer, sendBuffer.length, clientAddress, clientPort);

                serverSocket.send(sendPacket);
                System.out.println("Acknowledgment sent to client.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}