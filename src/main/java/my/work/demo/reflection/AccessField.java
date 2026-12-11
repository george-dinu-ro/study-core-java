package my.work.demo.reflection;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

public class AccessField {

    static void main() throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException, NoSuchFieldException {
        Constructor<Person> constructor = Person.class.getDeclaredConstructor();
        Person person = constructor.newInstance();

        Field name = Person.class.getDeclaredField("name");
        name.setAccessible(true);
        name.set(person, "Mark");

        System.out.println(person);
    }

}
