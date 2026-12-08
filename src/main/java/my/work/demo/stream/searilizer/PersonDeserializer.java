package my.work.demo.stream.searilizer;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class PersonDeserializer {

    private static final String PATH = "src/main/resources/";

    public static void deserialize() {
        var fileName = PATH + "person.ser";

        try (var inputStream = new FileInputStream(fileName);
             var objectInputStream = new ObjectInputStream(inputStream)) {

            var person = (Person) objectInputStream.readObject();
            System.out.println(person);

        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        new File(fileName).delete();
    }

}
