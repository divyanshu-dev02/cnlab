import java.net.*;

public class UDPClient {
    public static void main(String[] args) throws Exception {
        DatagramSocket skt = new DatagramSocket();

        String msg = "atme college ";
        byte[] b = msg.getBytes();

        InetAddress host = InetAddress.getByName("127.0.0.1");

        DatagramPacket request =
                new DatagramPacket(b, b.length, host, 6788);

        skt.send(request);

        byte[] buffer = new byte[1000];

        DatagramPacket reply =
                new DatagramPacket(buffer, buffer.length);

        skt.receive(reply);

        System.out.println("Client received: " +
                new String(reply.getData(), 0, reply.getLength()));

        skt.close();
    }
}