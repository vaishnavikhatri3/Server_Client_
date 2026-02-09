import java.io.*;
import java.net.*;
import java.util.*;

public class WardenServer {

    private static Set<StudentHandler> students = new HashSet<>();

    public static void main(String[] args) {
        int port = 6000;
        System.out.println(" Warden Server started...");

        try (ServerSocket serverSocket = new ServerSocket(port)) {

            // Thread for warden commands
            new Thread(() -> handleWardenCommands()).start();

            while (true) {
                Socket socket = serverSocket.accept();
                StudentHandler student = new StudentHandler(socket);
                students.add(student);
                student.start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    static void handleWardenCommands() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            String cmd = sc.nextLine();

            if (cmd.startsWith("/notice")) {
                String notice = cmd.substring(7);
                broadcast("HOSTEL NOTICE: " + notice);
            }
            else if (cmd.equals("/list")) {
                System.out.println(" Connected Students:");
                for (StudentHandler s : students) {
                    System.out.println("- " + s.name);
                }
            }
        }
    }

    static void broadcast(String msg) {
        for (StudentHandler s : students) {
            s.send(msg);
        }
    }

    static class StudentHandler extends Thread {
        Socket socket;
        BufferedReader in;
        PrintWriter out;
        String name;

        StudentHandler(Socket socket) {
            this.socket = socket;
        }

        public void run() {
            try {
                in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                out = new PrintWriter(socket.getOutputStream(), true);

                out.println("Enter your name:");
                name = in.readLine();

                out.println(" Access Granted");
                out.println("Welcome to CV Raman Hostel");
                out.println("Approved by Warden Vaishnavi Khatri");

                String msg;
                while ((msg = in.readLine()) != null) {

                    if (msg.startsWith("/complaint")) {
                        System.out.println("📝 Complaint from " + name + ": " + msg.substring(10));
                    }
                    else if (msg.equals("/emergency")) {
                        System.out.println(" EMERGENCY from " + name + " !!!");
                    }
                }

            } catch (IOException e) {
                System.out.println(name + " disconnected");
            }
        }

        void send(String msg) {
            out.println(msg);
        }
    }
}
