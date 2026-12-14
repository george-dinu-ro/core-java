package my.work.demo.network.socket;

import java.io.DataInputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class SocketServer {

    static void main() throws IOException {
        try (ServerSocket serverSocket = new ServerSocket(8080)) {
            System.out.println("Waiting for the client to connect on port 8080");

            try (Socket socket = serverSocket.accept()) {
                System.out.println("Accepted connection from " + socket.getInetAddress().getHostName());

                try (DataInputStream inputStream = new DataInputStream(socket.getInputStream())) {
                    String data = inputStream.readUTF();
                    System.out.println("Data received: " + data);
                }
            }
        }

    }

}
