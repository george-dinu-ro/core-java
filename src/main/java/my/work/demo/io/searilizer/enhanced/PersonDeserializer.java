package my.work.demo.io.searilizer.enhanced;

import my.work.demo.io.searilizer.Person;

import java.io.*;

public class PersonDeserializer {

    private static final String PATH = "src/main/resources/";

    public static void deserialize() {
        var fileName = PATH + "person.ser";

        try (var inputStream = new FileInputStream(fileName);
             var objectInputStream = new ObjectInputStream(inputStream)) {

            var deserializationFilter1 = ObjectInputFilter.Config.createFilter("my.work.demo.io.searilizer.*;java.base/*;!*");
            var deserializationFilter2 = ObjectInputFilter.allowFilter(clasz -> clasz.equals(Person.class), ObjectInputFilter.Status.REJECTED);
            var mergedFilter = ObjectInputFilter.merge(deserializationFilter1, deserializationFilter2);

            //chose any of above filters
            objectInputStream.setObjectInputFilter(mergedFilter);

            var person = (Person) objectInputStream.readObject();
            System.out.println(person);

        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        new File(fileName).delete();
    }

}
