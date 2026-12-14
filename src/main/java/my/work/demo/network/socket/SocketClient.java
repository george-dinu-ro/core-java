package my.work.demo.network.socket;

import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

public class SocketClient {

    static void main() throws IOException {
        try (Socket socket = new Socket("localhost", 8080)) {
            System.out.println("Connected to " + socket.getInetAddress().getHostName());

            try (DataOutputStream outputStream = new DataOutputStream(socket.getOutputStream())) {
                outputStream.writeUTF("hello server");
            }
        }
    }
}
