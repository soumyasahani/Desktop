
package ClientServerChat;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

public class ChatClient {

    public static void main(String[] args) {

        String serverIP = "192.168.137.124";
        int port = 5000;

        try (
            Socket socket = new Socket(serverIP, port);
            DataInputStream input =
                    new DataInputStream(socket.getInputStream());
            DataOutputStream output =
                    new DataOutputStream(socket.getOutputStream());
            Scanner sc = new Scanner(System.in)
        ) {

            // System.out.print("Enter your name: ");
            // String username = sc.nextLine();
            System.out.print("Enter your nickname: ");
            String username = sc.nextLine();

            // Send username to server
            output.writeUTF(username);
            output.flush();

            System.out.println("Connected to Chat Server!");
            System.out.println("Type /exit to leave the chat.");

            // Thread to receive messages
            Thread receiver = new Thread(() -> {

                try {
                    while (!socket.isClosed()) {

                        String message = input.readUTF();

                        System.out.println("\n" + message);
                        System.out.print("You: ");
                    }

                } catch (IOException e) {
                    System.out.println("\nDisconnected from server.");
                }
            });

            receiver.start();

            // Send messages
            while (true) {

                String message = sc.nextLine();

                if (message.equalsIgnoreCase("/exit")) {
                    break;
                }

                output.writeUTF(message);
                output.flush();
            }

        } catch (IOException e) {
            System.out.println("Unable to connect to server.");
            System.out.println("Make sure the server is running.");
        }
    }
}
