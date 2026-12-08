
package ClientServerChat;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class ClientHandler implements Runnable {

    private Socket socket;
    private DataInputStream input;
    private DataOutputStream output;
    private String username;

    // Stores all connected clients
    private static Set<ClientHandler> clients =
            ConcurrentHashMap.newKeySet();

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {

        try {
            input = new DataInputStream(socket.getInputStream());
            output = new DataOutputStream(socket.getOutputStream());

            // Receive username from client
            username = input.readUTF();

            clients.add(this);

            System.out.println(username + " joined the chat.");

            broadcast(username + " joined the chat!");

            String message;

            // Receive messages continuously
            while ((message = input.readUTF()) != null) {

                String chatMessage = username + ": " + message;

                System.out.println(chatMessage);

                broadcast(chatMessage);
            }

        } catch (IOException e) {
            System.out.println(username + " disconnected.");
        } finally {
            clients.remove(this);

            broadcast(username + " left the chat.");

            try {
                socket.close();
            } catch (IOException e) {
                System.out.println("Error closing connection.");
            }
        }
    }

    // Sends a message to all connected clients
    private void broadcast(String message) {

        for (ClientHandler client : clients) {

            try {
                client.output.writeUTF(message);
                client.output.flush();

            } catch (IOException e) {
                System.out.println("Message could not be sent.");
            }
        }
    }
}
