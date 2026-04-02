import java.net.ServerSocket;
import java.net.Socket;
import java.io.*;
import java.util.ArrayList;

public class Server {
    static ArrayList<PrintWriter> clients = new ArrayList<>();
    static int ID = 0;
    public static void main(String[] args) {
        int port = 4000;

        try {
            ServerSocket ss = new ServerSocket(port);
            System.out.println("--- SERVER RUNNING ---\n");
            System.out.println("----------------------");
            System.out.println(">> Server started on port " + port);

            while (true) {
                Socket s = ss.accept();
                System.out.println(">> New client connected :)");
                System.out.println("----------------------");

                new ClientHandler(s).start();
            }
        }
        catch (Exception e) {
            System.out.println("ERR . . . " + e.getMessage());
            System.out.println("----------------------");
        }
    }

    static class ClientHandler extends Thread {
        private Socket s;
        private BufferedReader in;
        private PrintWriter out;

        public ClientHandler(Socket s) {
            this.s = s;
            try {
                in = new BufferedReader(
                        new InputStreamReader(s.getInputStream())
                );
                out = new PrintWriter(s.getOutputStream(), true);
                clients.add(out);

            } catch (Exception e) {
                System.out.println("ERR . . . " + e.getMessage());
            }
        }
        public void run() {
            String msg;
            try {
                while ((msg = in.readLine()) != null) {
                    ID+=1;
                    System.out.println("Client " + ID + ": " + msg);
                    for (PrintWriter pw : clients) {
                        pw.println(msg);
                    }
                    if (msg.equals("exit")) break;
                }
                s.close();
                clients.remove(out);
                System.out.println(">> Client disconnected");
                System.out.println("----------------------");
            }
            catch (Exception e) {
                System.out.println("ERR . . . " + e.getMessage());
            }
        }
    }
}