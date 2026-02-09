import java.net.*;
import java.io.*;
import java.util.Scanner;

public class Client1 {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("10.64.50.249",5000);

            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Room Number: ");
            String room = sc.nextLine();

            System.out.print("Enter Complaint: ");
            String issue = sc.nextLine();

            String message = "(Room " + room + ") " + issue;
            out.println(message);

            System.out.println("Waiting for warden reply...");
            String reply = in.readLine();

            System.out.println("Warden says: " + reply);

            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}