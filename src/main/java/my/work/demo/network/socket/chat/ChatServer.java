package my.work.demo.network.socket.chat;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class ChatServer {
    static void main() throws IOException {
        try (ServerSocket serverSocket = new ServerSocket(9090)) {
            System.out.println("Waiting for the client to connect on port 9090");

            try (Socket socket = serverSocket.accept()) {
                System.out.println("Accepted connection from " + socket.getInetAddress().getHostName());

                try (DataInputStream dataInputStream = new DataInputStream(socket.getInputStream());
                     DataOutputStream dataOutputStream = new DataOutputStream(socket.getOutputStream());
                     BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in))) {

                    String messageReceived;
                    String messageToSend;

                    while (true) {
                        messageReceived = dataInputStream.readUTF();
                        System.out.println("Client: " + messageReceived);

                        if ("exit".equals(messageReceived)) {
                            break;
                        }

                        messageToSend = bufferedReader.readLine();
                        dataOutputStream.writeUTF(messageToSend);
                        dataOutputStream.flush();
                    }
                }
            }
        }
    }

}
