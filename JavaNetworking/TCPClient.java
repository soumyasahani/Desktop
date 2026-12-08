import java.net.*;
import java.io.*;

public class TCPClient {

    public static void main(String[] args) {

        try {
            Socket socket = new Socket("192.168.137.124", 5000);

            PrintWriter output = new PrintWriter(
                    socket.getOutputStream(), true);

            BufferedReader input = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            output.println("Hello Server!");

            String response = input.readLine();

            System.out.println("Server says: " + response);

            socket.close();

        } catch (IOException e) {
            System.out.println(e);
        }
    }
}