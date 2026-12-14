package my.work.demo.network.socket.chat;

import java.io.*;
import java.net.Socket;

public class ChatClient {
    static void main() throws IOException {

        try (Socket socket = new Socket("localhost", 9090)) {
            System.out.println("Connected to " + socket.getInetAddress().getHostName());

            try (DataInputStream dataInputStream = new DataInputStream(socket.getInputStream());
                 DataOutputStream dataOutputStream = new DataOutputStream(socket.getOutputStream());
                 BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in))) {

                String messageReceived;
                String messageToSend;

                while (true) {
                    messageToSend = bufferedReader.readLine();
                    dataOutputStream.writeUTF(messageToSend);
                    dataOutputStream.flush();

                    if ("exit".equals(messageToSend)) {
                        break;
                    }

                    messageReceived = dataInputStream.readUTF();
                    System.out.println("Server: " + messageReceived);
                }
            }
        }
    }

}
