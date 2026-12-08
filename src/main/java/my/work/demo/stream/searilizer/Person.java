package my.work.demo.stream.searilizer;

import java.io.Serializable;

public class Person implements Serializable {

    private final int id;

    private final String name;

    private final int age;

    private final transient String serialNumber;

    public Person(int id, String name, int age, String serialNumber) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.serialNumber = serialNumber;
    }

    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", serialNumber='" + serialNumber + '\'' +
                '}';
    }

}
