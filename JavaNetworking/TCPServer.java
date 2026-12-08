import java.net.*;
import java.io.*;

public class TCPServer {

    public static void main(String[] args) {

        try {
            ServerSocket serverSocket = new ServerSocket(5000);

            System.out.println("Server Started!");
            System.out.println("Waiting for client...");

            Socket socket = serverSocket.accept();

            System.out.println("Client Connected!");

            BufferedReader input = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter output = new PrintWriter(
                    socket.getOutputStream(), true);

            String message = input.readLine();

            System.out.println("Client says: " + message);

            output.println("Hello Client! Message received.");

            socket.close();
            serverSocket.close();

        } catch (IOException e) {
            System.out.println(e);
        }
    }
}