package my.work.demo.reflection;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class InvokeSetter {
    static void main() throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        Constructor<Person> constructor = Person.class.getDeclaredConstructor();
        Person person = constructor.newInstance();

        Method setName = Person.class.getMethod("setName", String.class);
        setName.invoke(person, "Dana");

        Method setAge = Person.class.getMethod("setAge", int.class);
        setAge.invoke(person, 30);

        System.out.println(person);
    }
}
