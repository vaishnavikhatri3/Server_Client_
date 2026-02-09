import java.net.*;

public class Server1 {
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("HOSTELCONNECT SERVER STARTED");
            System.out.println("Waiting for students...");

            while (true) { // multiple students
                Socket socket = serverSocket.accept();
                System.out.println("Student connected: " + socket.getInetAddress());
                new ClientHandler(socket).start(); // thread
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}