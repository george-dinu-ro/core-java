package my.work.demo.io.writer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class WriteString {

    static void main() throws IOException {
        Path path = null;

        try {
            path = Files.writeString(Files.createTempFile("my-test", ".txt"), "Hello from Java");
            String content = Files.readString(path);
            System.out.println(content);

        } catch (IOException e) {
            throw new RuntimeException(e);

        } finally {
            if (path != null) {
                Files.delete(path);
            }
        }
    }

}
