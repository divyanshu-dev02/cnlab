import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class TCPServer {
    private static final int PORT = 4000;
    private static final Path SHARED_DIRECTORY = Paths.get("shared");

    public static void main(String[] args) throws IOException {
        Files.createDirectories(SHARED_DIRECTORY);
        Path sharedDirectory = SHARED_DIRECTORY.toRealPath();

        try (ServerSocket serverSocket = new ServerSocket(
                PORT, 1, InetAddress.getByName("127.0.0.1"))) {
            System.out.println("Server ready for connection on port " + PORT);

            try (Socket socket = serverSocket.accept();
                 BufferedReader clientReader = new BufferedReader(
                         new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
                 PrintWriter clientWriter = new PrintWriter(
                         new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true)) {

                System.out.println("Connection is successful");
                sendRequestedFile(clientReader.readLine(), sharedDirectory, clientWriter);
            }
        }
    }

    private static void sendRequestedFile(String fileName, Path sharedDirectory,
                                          PrintWriter clientWriter) {
        if (fileName == null || !fileName.matches("[A-Za-z0-9][A-Za-z0-9._-]*")) {
            clientWriter.println("Invalid file name. Request a file inside the shared directory.");
            return;
        }

        Path requestedFile = sharedDirectory.resolve(fileName).normalize();
        if (!requestedFile.startsWith(sharedDirectory)) {
            clientWriter.println("Invalid file name. Request a file inside the shared directory.");
            return;
        }

        try {
            Path realFile = requestedFile.toRealPath();
            if (!realFile.startsWith(sharedDirectory) || !Files.isRegularFile(realFile)) {
                clientWriter.println("File not found or cannot be read");
                return;
            }

            try (BufferedReader fileReader = Files.newBufferedReader(realFile, StandardCharsets.UTF_8)) {
                String line;
                while ((line = fileReader.readLine()) != null)
                    clientWriter.println(line);
            }
        } catch (IOException e) {
            clientWriter.println("File not found or cannot be read");
        }
    }
}