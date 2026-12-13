import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class TCPClient {
    private static final int PORT = 4000;

    public static void main(String[] args) throws IOException {
        try (BufferedReader keyboard = new BufferedReader(new InputStreamReader(System.in));
             Socket socket = new Socket("127.0.0.1", PORT);
             BufferedReader serverReader = new BufferedReader(
                     new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter serverWriter = new PrintWriter(
                     new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true)) {

            System.out.print("Enter the file name to request from the server: ");
            String fileName = keyboard.readLine();
            if (fileName == null || fileName.isBlank()) {
                System.out.println("Invalid file name");
                return;
            }

            serverWriter.println(fileName);

            String line;
            while ((line = serverReader.readLine()) != null)
                System.out.println(line);
        }
    }
}