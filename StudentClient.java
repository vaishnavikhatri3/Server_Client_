import java.io.*;
import java.net.*;

public class StudentClient {

    public static void main(String[] args) {
        String serverIP = "SERVER_IP_HERE"; // change this
        int port = 6000;

        try {
            Socket socket = new Socket(serverIP, port);
            System.out.println("Connected to hostel server");

            BufferedReader serverIn =
                    new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter serverOut =
                    new PrintWriter(socket.getOutputStream(), true);
            BufferedReader keyboard =
                    new BufferedReader(new InputStreamReader(System.in));

            // Receive messages
            new Thread(() -> {
                try {
                    String msg;
                    while ((msg = serverIn.readLine()) != null) {
                        System.out.println(msg);
                    }
                } catch (IOException e) {
                    System.out.println("Disconnected");
                }
            }).start();

            // Send messages
            String input;
            while ((input = keyboard.readLine()) != null) {
                serverOut.println(input);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
