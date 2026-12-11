package my.work.demo.reflection;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.stream.Stream;

public class ClassMetadata {

    static void main() {
        Class<?> personClass = Person.class;
        System.out.println("Runtime class: " + personClass);

        Constructor<?>[] publicConstructors = personClass.getConstructors();
        System.out.println("\nPublic constructors");
        Stream.of(publicConstructors).forEach(System.out::println);

        Constructor<?>[] allConstructors = personClass.getDeclaredConstructors();
        System.out.println("\nAll constructors");
        Stream.of(allConstructors).forEach(System.out::println);

        Method[] allMethods = personClass.getDeclaredMethods();
        System.out.println("\nAll methods");
        Stream.of(allMethods).forEach(System.out::println);
    }

}
