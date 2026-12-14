package my.work.demo.io.searilizer.enhanced;

import my.work.demo.io.searilizer.Person;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class PersonSerializer {

    private static final String PATH = "src/main/resources/";

    public static void serialize(Person person) {
        try (var outputStream = new FileOutputStream(PATH + "person.ser");
             var objectOutputStream = new ObjectOutputStream(outputStream)) {

            objectOutputStream.writeObject(person);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
