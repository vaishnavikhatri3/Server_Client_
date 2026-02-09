import java.io.*;
import java.net.*;

public class Client {

    public static void main(String[] args) {
        String serverIP = "127.0.0.1"; 
        int port = 5000;

        try {
            Socket socket = new Socket(serverIP, port);
            System.out.println("Connected to server");

            BufferedReader serverInput =
                    new BufferedReader(new InputStreamReader(socket.getInputStream()));

            PrintWriter serverOutput =
                    new PrintWriter(socket.getOutputStream(), true);

            BufferedReader keyboard =
                    new BufferedReader(new InputStreamReader(System.in));

            new Thread(() -> {
                try {
                    String msg;
                    while ((msg = serverInput.readLine()) != null) {
                        System.out.println("From server: " + msg);
                    }
                } catch (IOException e) {
                    System.out.println("Disconnected from server");
                }
            }).start();
            String text;
            while ((text = keyboard.readLine()) != null) {
                serverOutput.println(text);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
