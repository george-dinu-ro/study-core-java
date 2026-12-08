package my.work.demo.stream.searilizer;

public class PersonSerializationTest {
    static void main() {
        var person = new Person(1, "John", 25, "a1");

        PersonSerializer.serialize(person);
        PersonDeserializer.deserialize();
    }
}
