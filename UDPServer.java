import java.net.*;

public class UDPServer {
    public static void main(String[] args) throws Exception {
        DatagramSocket skt = new DatagramSocket(6788);
        System.out.println("Server is started");

        byte[] buffer = new byte[1000];

        while (true) {
            DatagramPacket request =
                    new DatagramPacket(buffer, buffer.length);

            skt.receive(request);

            String msg = new String(request.getData(),
                    0, request.getLength());

            String[] words = msg.trim().split("\\s+");

            String response = words.length > 1
                    ? words[1].toUpperCase() + " from server to client"
                    : "Invalid message";

            byte[] b = response.getBytes();

            DatagramPacket reply = new DatagramPacket(
                    b, b.length, request.getAddress(), request.getPort());

            skt.send(reply);
        }
    }
}