import java.net.Socket;
import java.io.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 4000;

        try {
            System.out.println("--- CLIENT ---");
            System.out.println("Insert info after '>>', type 'exit' to Exit . . .\n");
            Socket s = new Socket(host, port);
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(s.getInputStream())
            );

            PrintWriter out = new PrintWriter(s.getOutputStream(), true);
            Scanner sc = new Scanner(System.in);
            new Thread(() -> {
                String msg;
                try {
                    while ((msg = in.readLine()) != null) {
                        System.out.println("\n<< " + msg);
                        System.out.print(">> ");
                    }
                }
                catch (Exception e) {}
            }).start();
            String msg;

            while (true) {
                System.out.print(">> ");
                msg = sc.nextLine();
                out.println(msg);
                if (msg.equals("exit")) {
                    System.out.println("--------------");
                    System.out.println("Goodbye . . .");
                    System.out.println("--------------");
                    break;
                }
            }
            s.close();
        }
        catch (Exception e) {
            System.out.println("ERR . . . " + e.getMessage());
            System.out.println("--------------");
        }
    }
}