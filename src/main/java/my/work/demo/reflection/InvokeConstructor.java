package my.work.demo.reflection;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class InvokeConstructor {
    static void main() throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        Constructor<Person> defaultConstructor = Person.class.getDeclaredConstructor();
        Person defaultInstance = defaultConstructor.newInstance();
        System.out.println(defaultInstance);
        System.out.println();

        Constructor<Person> parametrizedConstructor = Person.class.getConstructor(String.class, int.class);
        Person parametrizedInstance = parametrizedConstructor.newInstance("John", 30);
        System.out.println(parametrizedInstance);
    }

}
